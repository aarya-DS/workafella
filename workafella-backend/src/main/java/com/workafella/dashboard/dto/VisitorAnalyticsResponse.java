package com.workafella.dashboard.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VisitorAnalyticsResponse {
    private long activeVisitors;
    private long checkedInVisitors;
    private long checkedOutVisitors;
    private long expiredVisitors;
}