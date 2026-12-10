package com.inno.orderservice.event;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreatePaymentEvent {

    private String paymentId;
    private Long orderId;
    private Long userId;
    private PaymentStatus status;
}
