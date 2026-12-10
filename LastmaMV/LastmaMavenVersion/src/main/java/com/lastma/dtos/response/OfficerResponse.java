package com.lastma.dtos.response;

import lombok.Data;

@Data
public class OfficerResponse {
    private String id;
    private String fullName;
    private String email;
    private String officerNumber;
    private String phoneNumber;
    private boolean isActive;
}
