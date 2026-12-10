package com.lastma.data.repositories;

import com.lastma.data.models.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends MongoRepository<Ticket, String> {
    Optional<Ticket> findByTicketNumber(String ticketNumber);
    List<Ticket> findByVehicleId(String vehicleId);
    List<Ticket> findByIssuedByOfficerId(String issuedByOfficerId);
    long countByVehicleIdAndOffenceId(String vehicleId, String offenceId);
}
