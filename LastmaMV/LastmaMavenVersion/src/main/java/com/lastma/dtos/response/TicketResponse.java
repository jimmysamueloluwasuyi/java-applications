package com.lastma.dtos.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TicketResponse {
    private String id;
    private String offenceId;
    private String paymentMethod;
    private String vehicleId;
    private String issuedByOfficerId;
    private String ticketNumber;
    private String location;
    private String description;
    private String status;
    private int violationFee;
    private LocalDate issuedDate;
    private LocalDate dueDate;
    private String offenceCode;
    private String vehicleRegistrationNumber;
}
