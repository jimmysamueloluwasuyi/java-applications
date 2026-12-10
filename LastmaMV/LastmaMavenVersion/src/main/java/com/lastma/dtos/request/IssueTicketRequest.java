package com.lastma.dtos.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class IssueTicketRequest {
    private String offenceCode;
    private String vehicleRegistrationNumber;
    private String issuedByOfficerId;
    private String location;
    private String description;
    private LocalDate dueDate;
}
