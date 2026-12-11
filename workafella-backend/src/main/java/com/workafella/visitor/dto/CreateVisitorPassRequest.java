package com.workafella.visitor.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateVisitorPassRequest {

    private String visitorName;

    private String visitorEmail;

    private String visitorPhone;

    private String hostName;

    private String purpose;

    private String visitDate;

    private Long companyId;
}