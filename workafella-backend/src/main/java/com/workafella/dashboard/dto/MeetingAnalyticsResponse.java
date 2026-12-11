package com.workafella.dashboard.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MeetingAnalyticsResponse {
    private Long totalRooms;
    private Long totalBookings;
}