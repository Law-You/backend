package com.lawyou.dashboard.model.dto.Request;

import lombok.Data;

@Data
public class PaymentRequest {
    private Long bookingId;
    private String paymentMethod;
    private String paymentGateway;
}

