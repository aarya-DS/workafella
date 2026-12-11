package com.workafella.user.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateClientResponse {

    private Long userId;

    private String fullName;

    private String email;

    private String role;

    private String companyName;

    private String message;
}