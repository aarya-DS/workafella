package com.workafella.company.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCompanyRequest {

    private String companyName;

    private Integer allocatedSeats;

    private Double seatCost;

    private String ownerName;

    private String loginEmail;

    private String password;

    private String phoneNumber;
}