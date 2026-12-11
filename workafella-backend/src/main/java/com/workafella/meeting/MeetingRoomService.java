package com.workafella.meeting;

import com.workafella.meeting.dto.CreateMeetingRoomRequest;
import com.workafella.meeting.dto.MeetingRoomDashboardResponse;
import com.workafella.meeting.dto.MeetingRoomStatusResponse;
import com.workafella.meeting.dto.UpcomingBookingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MeetingRoomService {

    private final MeetingRoomRepository meetingRoomRepository;
    private final MeetingBookingRepository meetingBookingRepository;

    public MeetingRoom createRoom(
            CreateMeetingRoomRequest request) {

        MeetingRoom room = MeetingRoom.builder()
                .roomName(request.getRoomName())
                .capacity(request.getCapacity())
                .active(true)
                .build();

        return meetingRoomRepository.save(room);
    }

    public List<MeetingRoom> getAllRooms() {
        return meetingRoomRepository.findAll()
                .stream()
                .filter(MeetingRoom::getActive)
                .toList();
    }

    public List<MeetingRoomStatusResponse> getRoomStatuses() {

        LocalDateTime now = LocalDateTime.now();

        List<MeetingBooking> activeBookings =
                meetingBookingRepository
                        .findByStartTimeLessThanEqualAndEndTimeGreaterThanEqual(
                                now,
                                now
                        );

        return meetingRoomRepository.findAll()
                .stream()
                .filter(MeetingRoom::getActive)
                .map(room -> {

                    MeetingBooking currentBooking =
                            activeBookings.stream()
                                    .filter(b ->
                                            b.getMeetingRoom()
                                                    .getId()
                                                    .equals(room.getId()))
                                    .findFirst()
                                    .orElse(null);

                    MeetingBooking nextBooking =
                            meetingBookingRepository
                                    .findByMeetingRoomId(room.getId())
                                    .stream()
                                    .filter(b ->
                                            b.getStartTime()
                                                    .isAfter(now))
                                    .sorted(
                                            Comparator.comparing(
                                                    MeetingBooking::getStartTime
                                            )
                                    )
                                    .findFirst()
                                    .orElse(null);

                    String status = "AVAILABLE";

                    MeetingBooking bookingToShow = null;

                    if (currentBooking != null) {

                        status = "OCCUPIED";
                        bookingToShow = currentBooking;

                    } else if (nextBooking != null) {

                        status = "UPCOMING";
                        bookingToShow = nextBooking;
                    }

                    return MeetingRoomStatusResponse.builder()

                            .id(room.getId())

                            .roomName(room.getRoomName())

                            .capacity(room.getCapacity())

                            .status(status)

                            .companyName(
                                    bookingToShow != null
                                            ? bookingToShow
                                            .getCompany()
                                            .getCompanyName()
                                            : "-"
                            )

                            .bookedBy(
                                    bookingToShow != null
                                            ? bookingToShow
                                            .getBookedBy()
                                            : "-"
                            )

                            .startTime(
                                    bookingToShow != null
                                            ? bookingToShow
                                            .getStartTime()
                                            .toString()
                                            : "-"
                            )

                            .endTime(
                                    bookingToShow != null
                                            ? bookingToShow
                                            .getEndTime()
                                            .toString()
                                            : "-"
                            )

                            .purpose(
                                    bookingToShow != null
                                            ? bookingToShow
                                            .getPurpose()
                                            : "-"
                            )

                            .build();
                })
                .toList();
    }

    public MeetingRoomDashboardResponse getMeetingRoomDashboard() {
        LocalDateTime now = LocalDateTime.now();
        LocalDate today = now.toLocalDate();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        List<MeetingRoom> allRooms = meetingRoomRepository.findAll()
                .stream().filter(MeetingRoom::getActive).collect(Collectors.toList());

        // Current active bookings
        List<MeetingBooking> activeBookings =
                meetingBookingRepository.findByStartTimeLessThanEqualAndEndTimeGreaterThanEqual(now, now);

        int occupiedCount = 0;
        for (MeetingRoom room : allRooms) {
            boolean isOccupied = activeBookings.stream()
                    .anyMatch(b -> b.getMeetingRoom().getId().equals(room.getId()));
            if (isOccupied) occupiedCount++;
        }

        int totalRooms = allRooms.size();
        int utilization = totalRooms > 0 ? (int) Math.round((double) occupiedCount / totalRooms * 100) : 0;

        // Today's bookings
        int todaysBookings = 0;
        List<MeetingBooking> allBookings = meetingBookingRepository.findAll();
        for (MeetingBooking b : allBookings) {
            if (b.getStartTime().toLocalDate().equals(today)) {
                todaysBookings++;
            }
        }

        // Room statuses for the table
        List<MeetingRoomStatusResponse> roomStatuses = getRoomStatuses();

        // Upcoming bookings (future bookings from now)
        List<UpcomingBookingResponse> upcomingBookings = allBookings.stream()
                .filter(b -> b.getStartTime().isAfter(now) || 
                        (b.getStartTime().isBefore(now) && b.getEndTime().isAfter(now)))
                .sorted(Comparator.comparing(MeetingBooking::getStartTime))
                .limit(10)
                .map(b -> UpcomingBookingResponse.builder()
                        .id(b.getId())
                        .time(b.getStartTime().format(timeFormatter))
                        .roomName(b.getMeetingRoom().getRoomName())
                        .capacity(b.getMeetingRoom().getCapacity())
                        .companyName(b.getCompany() != null ? b.getCompany().getCompanyName() : "-")
                        .status("Confirmed")
                        .build())
                .collect(Collectors.toList());

        return MeetingRoomDashboardResponse.builder()
                .roomUtilization(utilization)
                .totalRooms(totalRooms)
                .todaysBookings(todaysBookings)
                .underMaintenance(2) // Mock
                .rooms(roomStatuses)
                .upcomingBookings(upcomingBookings)
                .build();
    }
}