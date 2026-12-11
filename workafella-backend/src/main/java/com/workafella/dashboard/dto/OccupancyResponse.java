package com.workafella.dashboard.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class OccupancyResponse {
    private Integer totalSeats;
    private Integer allocatedSeats;
    private Double occupancyPercentage;
}