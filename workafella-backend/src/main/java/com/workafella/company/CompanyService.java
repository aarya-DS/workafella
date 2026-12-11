package com.workafella.company;

import com.workafella.company.dto.CreateCompanyRequest;
import com.workafella.company.dto.CompanyCardResponse;
import com.workafella.company.dto.CompanyDashboardResponse;
import com.workafella.invoice.Invoice;
import com.workafella.invoice.InvoiceRepository;
import com.workafella.invoice.InvoiceStatus;
import com.workafella.user.User;
import com.workafella.user.UserRepository;
import com.workafella.user.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final InvoiceRepository invoiceRepository;

    public Company createCompany(CreateCompanyRequest request) {

        Double costPerSeat = request.getSeatCost();
        if (costPerSeat == null) {
            costPerSeat = 100.0;
        }
        Double monthlyCost = request.getAllocatedSeats() * costPerSeat;

        Company company = Company.builder()
                .companyName(request.getCompanyName())
                .allocatedSeats(request.getAllocatedSeats())
                .seatCost(costPerSeat)
                .monthlyCost(monthlyCost)
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Company savedCompany = companyRepository.save(company);

        if (request.getLoginEmail() != null && !request.getLoginEmail().isEmpty()) {
            User owner = User.builder()
                    .fullName(request.getOwnerName())
                    .email(request.getLoginEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .phoneNumber(request.getPhoneNumber())
                    .role(Role.CLIENT)
                    .company(savedCompany)
                    .active(true)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();
            userRepository.save(owner);
        }

        return savedCompany;
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompany(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found"));
    }

    public CompanyDashboardResponse getCompanyDashboard() {
        List<Company> companies = companyRepository.findAll();
        
        int occupiedSeats = 0;
        int totalSeats = 400; // Mock total capacity
        double monthlyRevenue = 0.0;
        int activeCompanies = 0;

        List<CompanyCardResponse> companyCards = new ArrayList<>();

        for (Company company : companies) {
            if ("ACTIVE".equalsIgnoreCase(company.getStatus())) {
                activeCompanies++;
                occupiedSeats += company.getAllocatedSeats() != null ? company.getAllocatedSeats() : 0;
                monthlyRevenue += company.getMonthlyCost() != null ? company.getMonthlyCost() : 0.0;
            }

            // Fetch invoice status
            List<Invoice> invoices = invoiceRepository.findByCompanyId(company.getId());
            invoices.sort(Comparator.comparing(Invoice::getCreatedAt).reversed());
            
            String invoiceStatus = "Invoice Paid";
            String invoiceDueText = "";
            
            if (!invoices.isEmpty()) {
                Invoice latestInvoice = invoices.get(0);
                if (latestInvoice.getStatus() == InvoiceStatus.PENDING) {
                    invoiceStatus = "Invoice due";
                    long daysBetween = ChronoUnit.DAYS.between(LocalDateTime.now().toLocalDate(), latestInvoice.getDueDate());
                    invoiceDueText = daysBetween > 0 ? "Due in " + daysBetween + " days" : "Overdue";
                } else if (latestInvoice.getStatus() == InvoiceStatus.OVERDUE) {
                    invoiceStatus = "Overdue";
                    invoiceDueText = "Action required";
                }
            }

            // Mock meeting hours
            int allocatedHours = (company.getAllocatedSeats() != null ? company.getAllocatedSeats() : 0);
            int usedHours = (int) (allocatedHours * 0.36); // Mock 36% usage

            companyCards.add(CompanyCardResponse.builder()
                    .id(company.getId())
                    .companyName(company.getCompanyName())
                    .status("Active")
                    .allocatedSeats(company.getAllocatedSeats())
                    .meetingHoursUsed(usedHours)
                    .meetingHoursAllocated(allocatedHours)
                    .invoiceStatus(invoiceStatus)
                    .invoiceDueText(invoiceDueText)
                    .build());
        }

        return CompanyDashboardResponse.builder()
                .occupiedSeats(occupiedSeats)
                .totalSeats(totalSeats)
                .totalCompanies(companies.size())
                .activeCompanies(activeCompanies)
                .monthlyRevenue(monthlyRevenue)
                .pendingRequests(3) // Mock
                .activeTags(activeCompanies)
                .pendingTags(2) // Mock
                .expiredTags(1) // Mock
                .companies(companyCards)
                .build();
    }
}