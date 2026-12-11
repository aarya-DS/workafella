package com.workafella.visitor;

import com.workafella.company.Company;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "visitor_passes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorPass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String visitorName;
    private String visitorEmail;
    private String visitorPhone;
    private String hostName;
    private String purpose;
    private LocalDate visitDate;
    private String visitorCode;

    private String permittedTime;

    private String documentIdentifier;

    @ManyToOne
    private Company company;

    @Enumerated(EnumType.STRING)
    private VisitorStatus status;

    private String qrCode;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;

    @PrePersist
    public void prePersist() {
        if (status == null) {
            status = VisitorStatus.ACTIVE;
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}