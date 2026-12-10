package com.lastma.dtos.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentResponse {
    private String id;
    private String ticketId;
    private String paymentMethod;
    private String paymentReference;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
}
