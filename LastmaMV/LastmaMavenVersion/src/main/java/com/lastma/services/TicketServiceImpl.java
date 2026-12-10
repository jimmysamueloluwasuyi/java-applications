package com.lastma.services;

import com.lastma.data.models.Offence;
import com.lastma.data.models.Officer;
import com.lastma.data.models.Ticket;
import com.lastma.data.models.Vehicle;
import com.lastma.data.repositories.OffenceRepository;
import com.lastma.data.repositories.OfficerRepository;
import com.lastma.data.repositories.TicketRepository;
import com.lastma.data.repositories.VehicleRepository;
import com.lastma.dtos.request.IssueTicketRequest;
import com.lastma.dtos.response.TicketResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.lastma.utils.TicketServiceMappers.mapResponse;

@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private OfficerRepository officerRepository;

    @Autowired
    private OffenceRepository offenceRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public TicketResponse issueTicket(IssueTicketRequest request) {
        Optional<Officer> officerResult = officerRepository.findById(request.getIssuedByOfficerId());
        if (officerResult.isEmpty()) {
            throw new IllegalArgumentException("Officer not found");
        }
        Officer officer = officerResult.get();
        if (!officer.isActive()) {
            throw new IllegalArgumentException("Officer is not active");
        }

        Optional<Offence> offenceResult = offenceRepository.findByCode(request.getOffenceCode());
        if (offenceResult.isEmpty()) {
            throw new IllegalArgumentException("Offence not found");
        }
        Offence offence = offenceResult.get();

        Optional<Vehicle> vehicleResult = vehicleRepository.findByRegistrationNumber(request.getVehicleRegistrationNumber());
        if (vehicleResult.isEmpty()) {
            throw new IllegalArgumentException("Vehicle not found");
        }
        Vehicle vehicle = vehicleResult.get();

        long previousOffences = ticketRepository.countByVehicleIdAndOffenceId(vehicle.getId(), offence.getId());
        int fee = previousOffences > 0 ? offence.getSubsequentOffenceFine() : offence.getFirstOffenceFine();

        Ticket ticket = new Ticket();
        ticket.setOffenceId(offence.getId());
        ticket.setOffenceCode(offence.getCode());
        ticket.setVehicleId(vehicle.getId());
        ticket.setVehicleRegistrationNumber(vehicle.getRegistrationNumber());
        ticket.setIssuedByOfficerId(officer.getId());
        ticket.setLocation(request.getLocation());
        ticket.setDescription(request.getDescription() != null ? request.getDescription() : offence.getDescription());
        ticket.setTicketNumber("TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        ticket.setStatus("UNPAID");
        ticket.setViolationFee(fee);
        ticket.setIssuedDate(LocalDate.now());
        ticket.setDueDate(request.getDueDate() != null ? request.getDueDate() : LocalDate.now().plusDays(14));

        Ticket savedTicket = ticketRepository.save(ticket);
        return mapResponse(savedTicket);
    }

    @Override
    public TicketResponse findTicketByNumber(String ticketNumber) {
        Optional<Ticket> result = ticketRepository.findByTicketNumber(ticketNumber);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Ticket not found");
        }
        return mapResponse(result.get());
    }

    @Override
    public List<TicketResponse> findTicketsByVehicleId(String vehicleId) {
        List<Ticket> tickets = ticketRepository.findByVehicleId(vehicleId);
        List<TicketResponse> responses = new ArrayList<>();
        for (Ticket ticket : tickets) {
            responses.add(mapResponse(ticket));
        }
        return responses;
    }

    @Override
    public List<TicketResponse> findTicketsByOfficerId(String officerId) {
        List<Ticket> tickets = ticketRepository.findByIssuedByOfficerId(officerId);
        List<TicketResponse> responses = new ArrayList<>();
        for (Ticket ticket : tickets) {
            responses.add(mapResponse(ticket));
        }
        return responses;
    }

    @Override
    public List<TicketResponse> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        List<TicketResponse> responses = new ArrayList<>();
        for (Ticket ticket : tickets) {
            responses.add(mapResponse(ticket));
        }
        return responses;
    }
}
