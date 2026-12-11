package com.workafella.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private String email;
    private String role;
    private String message;
    private Long userId;
    private String fullName;
    private Long companyId;
    private String companyName;
}