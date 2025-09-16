package me.nthquyen.project.kafka.service;

import lombok.RequiredArgsConstructor;
import me.nthquyen.project.kafka.dto.OrderRequest;
import me.nthquyen.project.kafka.entity.Order;
import me.nthquyen.project.kafka.kafka.OrderProducer;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderProducer producer;

    public Order createAndSendOrder(OrderRequest request) {
        String id = UUID.randomUUID().toString();
        Order order = new Order(
                id,
                request.getProductName(),
                request.getQuantity(),
                request.getPrice(),
                Instant.now()
        );
        producer.sendOrder(order);
        return order;
    }
}