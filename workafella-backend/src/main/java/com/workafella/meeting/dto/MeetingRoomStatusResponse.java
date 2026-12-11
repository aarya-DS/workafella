package com.workafella.meeting.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MeetingRoomStatusResponse {

    private Long id;

    private String roomName;

    private Integer capacity;

    private String status;

    private String companyName;

    private String bookedBy;

    private String startTime;

    private String endTime;

    private String purpose;
}