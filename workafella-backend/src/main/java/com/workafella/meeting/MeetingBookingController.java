package com.workafella.meeting;

import com.workafella.meeting.dto.CreateMeetingBookingRequest;
import com.workafella.meeting.dto.MeetingBookingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.workafella.meeting.dto.MeetingHistoryResponse;
import java.util.List;

@RestController
@RequestMapping("/api/meeting-bookings")
@RequiredArgsConstructor
public class MeetingBookingController {

    private final MeetingBookingService meetingBookingService;

    @PostMapping
    public MeetingBookingResponse bookRoom(
            @RequestBody CreateMeetingBookingRequest request) {

        return meetingBookingService.bookRoom(request);
    }
    @GetMapping("/company/{companyId}")
    public List<MeetingHistoryResponse> getCompanyBookings(
            @PathVariable Long companyId) {

        return meetingBookingService.getCompanyBookings(companyId);
    }

    @GetMapping
    public List<MeetingBooking> getAllBookings() {
        return meetingBookingService.getAllBookings();
    }
}