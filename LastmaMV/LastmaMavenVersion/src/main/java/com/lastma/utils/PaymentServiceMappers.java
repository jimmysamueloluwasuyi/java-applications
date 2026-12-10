package com.lastma.utils;

import com.lastma.data.models.Payment;
import com.lastma.dtos.response.PaymentResponse;

public class PaymentServiceMappers {

    public static PaymentResponse mapResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setTicketId(payment.getTicketId());
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setPaymentReference(payment.getPaymentReference());
        response.setAmount(payment.getAmount());
        response.setPaymentDate(payment.getPaymentDate());
        return response;
    }
}
