package com.workafella.meeting;

import com.workafella.meeting.dto.CreateMeetingRoomRequest;
import com.workafella.meeting.dto.MeetingRoomDashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.workafella.meeting.dto.MeetingRoomStatusResponse;
import java.util.List;

@RestController
@RequestMapping("/api/meeting-rooms")
@RequiredArgsConstructor
public class MeetingRoomController {

    private final MeetingRoomService meetingRoomService;

    @PostMapping
    public MeetingRoom createRoom(
            @RequestBody CreateMeetingRoomRequest request) {

        return meetingRoomService.createRoom(request);
    }

    @GetMapping
    public java.util.List<MeetingRoom> getAllRooms() {
        return meetingRoomService.getAllRooms();
    }

    @GetMapping("/status")
    public List<MeetingRoomStatusResponse> getRoomStatuses() {
        return meetingRoomService.getRoomStatuses();
    }

    @GetMapping("/dashboard")
    public MeetingRoomDashboardResponse getMeetingRoomDashboard() {
        return meetingRoomService.getMeetingRoomDashboard();
    }
}