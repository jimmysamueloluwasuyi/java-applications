package com.lastma.dtos.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MakePaymentRequest {
    private String ticketId;
    private String paymentMethod;
    private BigDecimal amount;
}
