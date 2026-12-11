package com.workafella.invoice.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateInvoiceResponse {

    private Long invoiceId;

    private String invoiceNumber;

    private String companyName;

    private Double totalAmount;

    private String status;

    private String message;
}