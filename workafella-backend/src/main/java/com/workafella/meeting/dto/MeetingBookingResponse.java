package com.workafella.meeting.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MeetingBookingResponse {

    private Long bookingId;

    private String roomName;

    private String companyName;

    private String bookedBy;

    private String startTime;

    private String endTime;

    private Integer attendees;

    private String purpose;

    private String message;
}