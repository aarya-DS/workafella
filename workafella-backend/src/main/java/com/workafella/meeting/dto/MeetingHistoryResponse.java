package com.workafella.meeting.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MeetingHistoryResponse {

    private Long bookingId;
    private String roomName;
    private String bookedBy;
    private String startTime;
    private String endTime;
    private String purpose;
}