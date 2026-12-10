package com.inno.orderservice.consumer;

import com.inno.orderservice.entity.OrderStatus;
import com.inno.orderservice.event.CreatePaymentEvent;
import com.inno.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentEventConsumer {

    private final OrderService orderService;

    @KafkaListener(topics = "${app.kafka.topics.create-payment}")
    public void handle(CreatePaymentEvent event) {
        log.info("Received payment event: paymentId={}, orderId={}, status={}",
                event.getPaymentId(), event.getOrderId(), event.getStatus());

        switch (event.getStatus()) {
            case SUCCESS -> orderService.updateStatusByPayment(event.getOrderId(), OrderStatus.COMPLETED);
            case FAILED -> orderService.updateStatusByPayment(event.getOrderId(), OrderStatus.CANCELLED);
        }
    }
}
