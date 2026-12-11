package com.workafella.meeting;

import com.workafella.company.Company;
import com.workafella.company.CompanyRepository;
import com.workafella.meeting.dto.CreateMeetingBookingRequest;
import com.workafella.meeting.dto.MeetingBookingResponse;
import com.workafella.meeting.dto.MeetingHistoryResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MeetingBookingService {

    private final MeetingRoomRepository roomRepository;
    private final MeetingBookingRepository bookingRepository;
    private final CompanyRepository companyRepository;

    public MeetingBookingResponse bookRoom(
            CreateMeetingBookingRequest request) {

        MeetingRoom room = roomRepository.findById(
                        request.getRoomId())
                .orElseThrow(() ->
                        new RuntimeException("Room not found"));

        Company company = companyRepository.findById(
                        request.getCompanyId())
                .orElseThrow(() ->
                        new RuntimeException("Company not found"));

        LocalDateTime start =
                LocalDateTime.parse(request.getStartTime());

        LocalDateTime end =
                LocalDateTime.parse(request.getEndTime());

        if (request.getAttendees() > room.getCapacity()) {
            throw new RuntimeException(
                    "Room capacity exceeded");
        }

        boolean alreadyBooked =
                bookingRepository
                        .existsByMeetingRoomIdAndStartTimeLessThanAndEndTimeGreaterThan(
                                room.getId(),
                                end,
                                start
                        );

        if (alreadyBooked) {
            throw new RuntimeException(
                    "Meeting room already booked");
        }

        MeetingBooking booking =
                MeetingBooking.builder()
                        .meetingRoom(room)
                        .company(company)
                        .bookedBy(request.getBookedBy())
                        .startTime(start)
                        .endTime(end)
                        .attendees(request.getAttendees())
                        .purpose(request.getPurpose())
                        .build();

        MeetingBooking saved =
                bookingRepository.save(booking);

        return MeetingBookingResponse.builder()
                .bookingId(saved.getId())
                .roomName(room.getRoomName())
                .companyName(company.getCompanyName())
                .bookedBy(saved.getBookedBy())
                .startTime(saved.getStartTime().toString())
                .endTime(saved.getEndTime().toString())
                .attendees(saved.getAttendees())
                .purpose(saved.getPurpose())
                .message("Meeting Room Booked Successfully")
                .build();
    }
    public List<MeetingHistoryResponse> getCompanyBookings(
        Long companyId) {

    return bookingRepository.findByCompanyId(companyId)
            .stream()
            .map(booking -> MeetingHistoryResponse.builder()
                    .bookingId(booking.getId())
                    .roomName(
                            booking.getMeetingRoom().getRoomName())
                    .bookedBy(booking.getBookedBy())
                    .startTime(
                            booking.getStartTime().toString())
                    .endTime(
                            booking.getEndTime().toString())
                    .purpose(booking.getPurpose())
                    .build())
            .toList();
    }

    public List<MeetingBooking> getAllBookings() {
        return bookingRepository.findAll();
    }
}