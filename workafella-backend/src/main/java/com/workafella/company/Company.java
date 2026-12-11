package com.workafella.company;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.workafella.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@Entity
@Table(name = "companies")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private Integer allocatedSeats;

    private Double seatCost;

    private Double monthlyCost;

    private String status;

    private LocalDate contractStartDate;

    private LocalDate contractEndDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "company")
    @JsonManagedReference
    private List<User> users;
}