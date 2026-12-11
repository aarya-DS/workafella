package com.workafella.visitor.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VisitorCheckResponse {

    private Long passId;

    private String visitorName;

    private String status;

    private String message;
}