package com.workafella.invoice;

import com.workafella.company.Company;
import com.workafella.company.CompanyRepository;
import com.workafella.invoice.dto.CreateInvoiceRequest;
import com.workafella.invoice.dto.CreateInvoiceResponse;
import com.workafella.invoice.dto.InvoiceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import com.workafella.invoice.dto.InvoiceSummaryResponse;
import com.workafella.invoice.dto.PaymentActivityResponse;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final CompanyRepository companyRepository;

    public CreateInvoiceResponse generateInvoice(
            CreateInvoiceRequest request) {

        Company company = companyRepository.findById(
                        request.getCompanyId())
                .orElseThrow(() ->
                        new RuntimeException("Company not found"));

        String invoiceNumber =
                "WF-" + System.currentTimeMillis();

        Invoice invoice = Invoice.builder()
                .invoiceNumber(invoiceNumber)
                .company(company)
                .seatCount(company.getAllocatedSeats())
                .seatCost(company.getSeatCost())
                .totalAmount(company.getMonthlyCost())
                .invoiceDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(5))
                .status(InvoiceStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Invoice savedInvoice =
                invoiceRepository.save(invoice);

        return CreateInvoiceResponse.builder()
                .invoiceId(savedInvoice.getId())
                .invoiceNumber(savedInvoice.getInvoiceNumber())
                .companyName(company.getCompanyName())
                .totalAmount(savedInvoice.getTotalAmount())
                .status(savedInvoice.getStatus().name())
                .message("Invoice Generated Successfully")
                .build();
    }

    public List<InvoiceResponse> getCompanyInvoices(
            Long companyId) {

        return invoiceRepository.findByCompanyId(companyId)
                .stream()
                .map(invoice -> InvoiceResponse.builder()
                        .invoiceId(invoice.getId())
                        .invoiceNumber(invoice.getInvoiceNumber())
                        .totalAmount(invoice.getTotalAmount())
                        .status(invoice.getStatus().name())
                        .invoiceDate(invoice.getInvoiceDate().toString())
                        .dueDate(invoice.getDueDate().toString())
                        .build())
                .toList();
    }

    public InvoiceResponse markInvoicePaid(Long invoiceId) {

    Invoice invoice = invoiceRepository.findById(invoiceId)
            .orElseThrow(() ->
                    new RuntimeException("Invoice not found"));

    invoice.setStatus(InvoiceStatus.PAID);
    invoice.setUpdatedAt(LocalDateTime.now());

    Invoice savedInvoice = invoiceRepository.save(invoice);

    return InvoiceResponse.builder()
            .invoiceId(savedInvoice.getId())
            .invoiceNumber(savedInvoice.getInvoiceNumber())
            .totalAmount(savedInvoice.getTotalAmount())
            .status(savedInvoice.getStatus().name())
            .invoiceDate(savedInvoice.getInvoiceDate().toString())
            .dueDate(savedInvoice.getDueDate().toString())
            .build();
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public InvoiceSummaryResponse getInvoiceSummary() {
        List<Invoice> allInvoices = invoiceRepository.findAll();
        
        double collected = 0.0;
        double total = 0.0;
        double pending = 0.0;
        double overdue = 0.0;

        for (Invoice invoice : allInvoices) {
            double amount = invoice.getTotalAmount() != null ? invoice.getTotalAmount() : 0.0;
            total += amount;
            
            if (invoice.getStatus() == InvoiceStatus.PAID) {
                collected += amount;
            } else if (invoice.getStatus() == InvoiceStatus.PENDING) {
                pending += amount;
            } else if (invoice.getStatus() == InvoiceStatus.OVERDUE) {
                overdue += amount;
            }
        }

        double percentage = total > 0 ? (collected / total) * 100 : 0.0;

        return InvoiceSummaryResponse.builder()
                .collectedRevenue(collected)
                .totalRevenue(total)
                .pendingRevenue(pending)
                .overdueRevenue(overdue)
                .collectedPercentage(percentage)
                .build();
    }

    public List<PaymentActivityResponse> getPaymentActivities() {
        List<Invoice> recentInvoices = invoiceRepository.findAll().stream()
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .limit(10)
                .collect(Collectors.toList());

        List<PaymentActivityResponse> activities = new ArrayList<>();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        for (Invoice invoice : recentInvoices) {
            String status = invoice.getStatus().name();
            String amountStr = String.format("₹ %.2fL", (invoice.getTotalAmount() != null ? invoice.getTotalAmount() : 0) / 100000.0);
            String title = "";
            String timeStr = invoice.getUpdatedAt() != null ? invoice.getUpdatedAt().format(timeFormatter) : "N/A";
            String dateStr = invoice.getUpdatedAt() != null ? invoice.getUpdatedAt().format(dateFormatter) : "N/A";
            
            if (status.equals("PAID")) {
                title = amountStr + " received";
            } else if (status.equals("PENDING")) {
                title = "Payment reminder sent";
            } else if (status.equals("OVERDUE")) {
                title = amountStr + " overdue";
            } else {
                title = "Invoice " + status.toLowerCase();
            }

            activities.add(PaymentActivityResponse.builder()
                    .id(invoice.getId().toString())
                    .title(title)
                    .amountText(amountStr)
                    .companyName(invoice.getCompany() != null ? invoice.getCompany().getCompanyName() : "Unknown")
                    .status(status.equals("PENDING") ? "Reminder sent" : (status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase()))
                    .time(timeStr)
                    .date(dateStr)
                    .build());
        }

        return activities;
    }
}
