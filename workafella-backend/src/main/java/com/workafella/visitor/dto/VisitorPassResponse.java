package com.workafella.visitor.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VisitorPassResponse {

    private Long passId;

    private String visitorName;

    private String companyName;

    private String status;

    private String visitDate;

    private String message;
}