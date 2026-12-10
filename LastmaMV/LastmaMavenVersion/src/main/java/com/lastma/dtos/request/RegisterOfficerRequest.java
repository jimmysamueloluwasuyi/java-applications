package com.lastma.dtos.request;

import lombok.Data;

@Data
public class RegisterOfficerRequest {
    private String fullName;
    private String email;
    private String officerNumber;
    private String phoneNumber;
    private String password;
}
