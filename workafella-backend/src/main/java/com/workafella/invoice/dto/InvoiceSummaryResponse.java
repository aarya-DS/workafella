package com.workafella.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceSummaryResponse {
    private Double collectedRevenue;
    private Double totalRevenue;
    private Double pendingRevenue;
    private Double overdueRevenue;
    private Double collectedPercentage;
}
