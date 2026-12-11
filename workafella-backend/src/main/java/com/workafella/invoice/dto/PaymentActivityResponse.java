package com.workafella.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentActivityResponse {
    private String id;
    private String title;
    private String amountText;
    private String companyName;
    private String status;
    private String time;
    private String date;
}
