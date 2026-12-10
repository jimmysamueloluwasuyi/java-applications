package com.lastma.dtos.request;

import lombok.Data;

@Data
public class LoginOfficerRequest {
    private String email;
    private String officerNumber;
    private String password;
}
