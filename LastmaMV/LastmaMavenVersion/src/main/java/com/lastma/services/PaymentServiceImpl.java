package com.lastma.services;

import com.lastma.data.models.Payment;
import com.lastma.data.models.Ticket;
import com.lastma.data.repositories.PaymentRepository;
import com.lastma.data.repositories.TicketRepository;
import com.lastma.dtos.request.MakePaymentRequest;
import com.lastma.dtos.response.PaymentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.lastma.utils.PaymentServiceMappers.mapResponse;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Override
    public PaymentResponse makePayment(MakePaymentRequest request) {
        Optional<Ticket> ticketResult = ticketRepository.findById(request.getTicketId());
        if (ticketResult.isEmpty()) {
            throw new IllegalArgumentException("Ticket not found");
        }
        Ticket ticket = ticketResult.get();

        if ("PAID".equals(ticket.getStatus())) {
            throw new IllegalArgumentException("Ticket has already been paid");
        }
        if ("DISMISSED".equals(ticket.getStatus())) {
            throw new IllegalArgumentException("Ticket has been dismissed");
        }

        BigDecimal ticketFee = BigDecimal.valueOf(ticket.getViolationFee());
        if (request.getAmount() == null || request.getAmount().compareTo(ticketFee) < 0) {
            throw new IllegalArgumentException("Amount is less than violation fee");
        }

        Payment payment = new Payment();
        payment.setTicketId(ticket.getId());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setAmount(request.getAmount());
        payment.setPaymentReference("PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment.setPaymentDate(LocalDateTime.now());

        ticket.setStatus("PAID");
        ticket.setPaymentMethod(request.getPaymentMethod());
        ticketRepository.save(ticket);

        Payment savedPayment = paymentRepository.save(payment);
        return mapResponse(savedPayment);
    }

    @Override
    public PaymentResponse findPaymentByReference(String paymentReference) {
        Optional<Payment> result = paymentRepository.findByPaymentReference(paymentReference);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Payment not found");
        }
        return mapResponse(result.get());
    }

    @Override
    public List<PaymentResponse> findPaymentsByTicketId(String ticketId) {
        List<Payment> payments = paymentRepository.findByTicketId(ticketId);
        List<PaymentResponse> responses = new ArrayList<>();
        for (Payment payment : payments) {
            responses.add(mapResponse(payment));
        }
        return responses;
    }

    @Override
    public List<PaymentResponse> getAllPayments() {
        List<Payment> payments = paymentRepository.findAll();
        List<PaymentResponse> responses = new ArrayList<>();
        for (Payment payment : payments) {
            responses.add(mapResponse(payment));
        }
        return responses;
    }
}
