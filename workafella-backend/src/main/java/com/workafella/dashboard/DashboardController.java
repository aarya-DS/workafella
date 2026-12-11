package com.workafella.dashboard;

import com.workafella.dashboard.dto.ClientDashboardResponse;
import com.workafella.dashboard.dto.DashboardResponse;
import com.workafella.dashboard.dto.MeetingAnalyticsResponse;
import com.workafella.dashboard.dto.OccupancyResponse;
import com.workafella.dashboard.dto.RevenueAnalyticsResponse;
import com.workafella.dashboard.dto.VisitorAnalyticsResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResponse dashboard() {
        return dashboardService.getDashboard();
    }

    @GetMapping("/revenue")
    public RevenueAnalyticsResponse revenue() {
        return dashboardService.getRevenueAnalytics();
    }

    @GetMapping("/occupancy")
    public OccupancyResponse occupancy() {
        return dashboardService.getOccupancy();
    }

    @GetMapping("/visitors")
    public VisitorAnalyticsResponse visitors() {
        return dashboardService.getVisitorAnalytics();
    }

    @GetMapping("/meetings")
    public MeetingAnalyticsResponse meetings() {
        return dashboardService.getMeetingAnalytics();
    }

    @GetMapping("/client/{companyId}")
    public ClientDashboardResponse clientDashboard(
        @PathVariable Long companyId
    ) {

        return dashboardService
                .getClientDashboard(companyId);
    }
}
