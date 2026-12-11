package com.workafella.meeting;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "meeting_rooms")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeetingRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomName;

    private Integer capacity;

    private Boolean active;
}