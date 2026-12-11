package com.workafella.visitor.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VisitorHistoryResponse {

    private Long passId;

    private String visitorName;

    private String hostName;

    private String purpose;

    private String visitDate;

    private String status;
}