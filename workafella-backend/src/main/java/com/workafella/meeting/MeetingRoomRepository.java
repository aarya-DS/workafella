package com.workafella.meeting;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MeetingRoomRepository
        extends JpaRepository<MeetingRoom, Long> {
}