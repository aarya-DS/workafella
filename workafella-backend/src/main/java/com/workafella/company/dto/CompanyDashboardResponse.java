package com.workafella.company.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDashboardResponse {
    private Integer occupiedSeats;
    private Integer totalSeats;
    private Integer totalCompanies;
    private Integer activeCompanies;
    private Double monthlyRevenue;
    private Integer pendingRequests;
    private Integer activeTags;
    private Integer pendingTags;
    private Integer expiredTags;
    private List<CompanyCardResponse> companies;
}
