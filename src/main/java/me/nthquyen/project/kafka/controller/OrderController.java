package me.nthquyen.project.kafka.controller;

import me.nthquyen.project.kafka.dto.OrderRequest;
import me.nthquyen.project.kafka.entity.Order;
import me.nthquyen.project.kafka.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest request) {
        Order order = service.createAndSendOrder(request);
        return ResponseEntity.ok("Order sent to Kafka with id: " + order.getId());
    }
}