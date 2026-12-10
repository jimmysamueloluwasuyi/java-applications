package com.lastma.services;

import com.lastma.dtos.request.MakePaymentRequest;
import com.lastma.dtos.response.PaymentResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PaymentService {

    PaymentResponse makePayment(MakePaymentRequest request);
    PaymentResponse findPaymentByReference(String paymentReference);
    List<PaymentResponse> findPaymentsByTicketId(String ticketId);
    List<PaymentResponse> getAllPayments();
}
