package com.lastma.services;

import com.lastma.dtos.request.IssueTicketRequest;
import com.lastma.dtos.response.TicketResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TicketService {

    TicketResponse issueTicket(IssueTicketRequest request);
    TicketResponse findTicketByNumber(String ticketNumber);
    List<TicketResponse> findTicketsByVehicleId(String vehicleId);
    List<TicketResponse> findTicketsByOfficerId(String officerId);
    List<TicketResponse> getAllTickets();
}
