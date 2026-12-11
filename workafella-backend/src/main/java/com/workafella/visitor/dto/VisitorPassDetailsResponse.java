package com.workafella.visitor.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class VisitorPassDetailsResponse {

    private Long id;

    private String visitorName;

    private String visitorEmail;

    private String visitorPhone;

    private String hostName;

    private String companyName;

    private String purpose;

    private LocalDate visitDate;

    private String status;
    private String visitorCode;
    private String permittedTime;
    private String documentIdentifier;
}