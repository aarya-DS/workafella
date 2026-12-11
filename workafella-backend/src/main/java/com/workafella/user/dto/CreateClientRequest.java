package com.workafella.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateClientRequest {

    private String fullName;

    private String email;

    private String password;

    private Long companyId;
}