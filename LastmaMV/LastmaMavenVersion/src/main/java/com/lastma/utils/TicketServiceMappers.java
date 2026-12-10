package com.lastma.utils;

import com.lastma.data.models.Ticket;
import com.lastma.dtos.response.TicketResponse;

public class TicketServiceMappers {

    public static TicketResponse mapResponse(Ticket ticket) {
        TicketResponse response = new TicketResponse();
        response.setId(ticket.getId());
        response.setOffenceId(ticket.getOffenceId());
        response.setPaymentMethod(ticket.getPaymentMethod());
        response.setVehicleId(ticket.getVehicleId());
        response.setIssuedByOfficerId(ticket.getIssuedByOfficerId());
        response.setTicketNumber(ticket.getTicketNumber());
        response.setLocation(ticket.getLocation());
        response.setDescription(ticket.getDescription());
        response.setStatus(ticket.getStatus());
        response.setViolationFee(ticket.getViolationFee());
        response.setIssuedDate(ticket.getIssuedDate());
        response.setDueDate(ticket.getDueDate());
        response.setOffenceCode(ticket.getOffenceCode());
        response.setVehicleRegistrationNumber(ticket.getVehicleRegistrationNumber());
        return response;
    }
}
