package com.workafella.invoice.pdf;

import com.workafella.invoice.Invoice;
import com.workafella.invoice.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
@RequiredArgsConstructor
public class InvoicePdfService {

    private final InvoiceRepository invoiceRepository;

    public byte[] generatePdf(Long invoiceId) throws Exception {

        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() ->
                        new RuntimeException("Invoice not found"));

        try (PDDocument document = new PDDocument()) {

            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream content =
                         new PDPageContentStream(document, page)) {

                content.beginText();

                content.setFont(
                        new PDType1Font(
                                Standard14Fonts.FontName.HELVETICA_BOLD),
                        14
                );

                content.newLineAtOffset(50, 700);

                content.showText("WORKAFELLA INVOICE");

                content.newLineAtOffset(0, -30);
                content.showText(
                        "Invoice Number: "
                                + invoice.getInvoiceNumber());

                content.newLineAtOffset(0, -20);
                content.showText(
                        "Company: "
                                + invoice.getCompany().getCompanyName());

                content.newLineAtOffset(0, -20);
                content.showText(
                        "Seats: "
                                + invoice.getSeatCount());

                content.newLineAtOffset(0, -20);
                content.showText(
                        "Seat Cost: "
                                + invoice.getSeatCost());

                content.newLineAtOffset(0, -20);
                content.showText(
                        "Total Amount: "
                                + invoice.getTotalAmount());

                content.newLineAtOffset(0, -20);
                content.showText(
                        "Status: "
                                + invoice.getStatus());

                content.endText();
            }

            ByteArrayOutputStream output =
                    new ByteArrayOutputStream();

            document.save(output);

            return output.toByteArray();
        }
    }
}