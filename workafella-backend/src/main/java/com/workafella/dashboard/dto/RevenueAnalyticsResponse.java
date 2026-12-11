package com.workafella.dashboard.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RevenueAnalyticsResponse {
    private Double totalRevenue;
    private Double paidRevenue;
    private Double pendingRevenue;
}