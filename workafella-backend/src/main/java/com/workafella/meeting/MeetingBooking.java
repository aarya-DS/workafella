package com.workafella.meeting;

import com.workafella.company.Company;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "meeting_bookings")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeetingBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private MeetingRoom meetingRoom;

    @ManyToOne
    private Company company;

    private String bookedBy;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Integer attendees;

    private String purpose;
}