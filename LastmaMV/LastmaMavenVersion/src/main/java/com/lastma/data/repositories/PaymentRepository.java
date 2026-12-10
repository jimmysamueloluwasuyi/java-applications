package com.lastma.data.repositories;

import com.lastma.data.models.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends MongoRepository<Payment, String> {
    Optional<Payment> findByPaymentReference(String paymentReference);
    List<Payment> findByTicketId(String ticketId);
}
