package com.workafella.meeting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMeetingBookingRequest {

    private Long roomId;

    private Long companyId;

    private String bookedBy;

    private String startTime;

    private String endTime;

    private Integer attendees;

    private String purpose;
}