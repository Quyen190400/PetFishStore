package me.nthquyen.project.kafka.kafka;

import lombok.RequiredArgsConstructor;
import me.nthquyen.project.kafka.entity.Order;
import me.nthquyen.project.kafka.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final OrderRepository repository;

    @KafkaListener(topics = "orders", groupId = "order_group", containerFactory = "kafkaListenerContainerFactory")
    public void listen(Order order) {
        System.out.println("[Consumer] Received: " + order);
        repository.save(order);
        System.out.println("[Consumer] Saved order id=" + order.getId());
    }
}