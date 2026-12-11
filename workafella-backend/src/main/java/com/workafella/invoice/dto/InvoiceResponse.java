package com.workafella.invoice.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InvoiceResponse {

    private Long invoiceId;
    private String invoiceNumber;
    private Double totalAmount;
    private String status;
    private String invoiceDate;
    private String dueDate;
}