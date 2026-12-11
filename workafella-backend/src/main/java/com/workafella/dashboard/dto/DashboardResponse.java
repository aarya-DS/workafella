package com.workafella.dashboard.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DashboardResponse {

    private Long totalCompanies;

    private Long totalClients;

    private Long totalInvoices;

    private Long pendingInvoices;

    private Long paidInvoices;

    private Long totalMeetingRooms;

    private Long totalBookings;

    private Long totalVisitors;

    private long activeVisitors;

    private long checkedInVisitors;

    private long checkedOutVisitors;

    private long expiredVisitors;

}