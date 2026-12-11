package com.workafella.dashboard.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ClientDashboardResponse {

    private long totalBookings;

    private long meetingsToday;

    private long activeVisitors;

    private long totalInvoices;

    private double invoiceAmount;

    private double hoursUsed;

    private double hoursRemaining;

    private double usagePercentage;
}