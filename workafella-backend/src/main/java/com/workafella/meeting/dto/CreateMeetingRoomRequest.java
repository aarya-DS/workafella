package com.workafella.meeting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMeetingRoomRequest {

    private String roomName;

    private Integer capacity;
}