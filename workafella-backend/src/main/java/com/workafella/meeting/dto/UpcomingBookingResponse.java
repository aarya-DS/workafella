package com.workafella.meeting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpcomingBookingResponse {
    private Long id;
    private String time;
    private String roomName;
    private Integer capacity;
    private String companyName;
    private String status;
}
