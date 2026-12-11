package com.workafella.meeting.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeetingRoomDashboardResponse {
    private Integer roomUtilization;
    private Integer totalRooms;
    private Integer todaysBookings;
    private Integer underMaintenance;
    private List<MeetingRoomStatusResponse> rooms;
    private List<UpcomingBookingResponse> upcomingBookings;
}
