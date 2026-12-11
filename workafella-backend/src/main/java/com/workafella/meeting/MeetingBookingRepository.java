package com.workafella.meeting;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MeetingBookingRepository
        extends JpaRepository<MeetingBooking, Long> {

    List<MeetingBooking> findByMeetingRoomId(Long roomId);

    List<MeetingBooking> findByCompanyId(Long companyId);

    boolean existsByMeetingRoomIdAndStartTimeLessThanAndEndTimeGreaterThan(
            Long roomId,
            LocalDateTime endTime,
            LocalDateTime startTime
    );

    List<MeetingBooking> findByStartTimeLessThanEqualAndEndTimeGreaterThanEqual(
            LocalDateTime currentTime1,
            LocalDateTime currentTime2
    );
}