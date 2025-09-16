package me.nthquyen.project.kafka.kafka;

import me.nthquyen.project.kafka.entity.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service

public class OrderProducer {

    private final KafkaTemplate<String, Order> kafkaTemplate;
    private final String topic;

    public OrderProducer(KafkaTemplate<String, Order> kafkaTemplate,
                         @Value("${app.kafka.topic:orders}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void sendOrder(Order order) {
        kafkaTemplate.send(topic, order.getId(), order);
        System.out.println("[Producer] Sent: " + order);
    }
}