package com.workafella.invoice;

import com.workafella.invoice.dto.CreateInvoiceRequest;
import com.workafella.invoice.dto.CreateInvoiceResponse;
import com.workafella.invoice.dto.InvoiceResponse;
import com.workafella.invoice.dto.InvoiceSummaryResponse;
import com.workafella.invoice.dto.PaymentActivityResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.workafella.invoice.pdf.InvoicePdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;
    private final InvoicePdfService invoicePdfService;

    @PostMapping
    public CreateInvoiceResponse generateInvoice(
            @RequestBody CreateInvoiceRequest request) {

        return invoiceService.generateInvoice(request);
    }

    @GetMapping("/company/{companyId}")
    public List<InvoiceResponse> getCompanyInvoices(
            @PathVariable Long companyId) {

        return invoiceService.getCompanyInvoices(companyId);
    }
    @PatchMapping("/{invoiceId}/pay")
    public InvoiceResponse markInvoicePaid(
            @PathVariable Long invoiceId) {

        return invoiceService.markInvoicePaid(invoiceId);
   }
   @GetMapping("/{invoiceId}/pdf")
public ResponseEntity<byte[]> downloadPdf(
        @PathVariable Long invoiceId)
        throws Exception {

    byte[] pdf =
            invoicePdfService.generatePdf(invoiceId);

    return ResponseEntity.ok()
            .header(
                    HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=invoice.pdf")
            .contentType(
                    MediaType.APPLICATION_PDF)
            .body(pdf);
    }

    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    @GetMapping("/summary")
    public InvoiceSummaryResponse getInvoiceSummary() {
        return invoiceService.getInvoiceSummary();
    }

    @GetMapping("/activities")
    public List<PaymentActivityResponse> getPaymentActivities() {
        return invoiceService.getPaymentActivities();
    }
}