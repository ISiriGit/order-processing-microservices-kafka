package com.example.orderservice.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.orderservice.event.OrderCreatedEvent;

@Service
public class OrderEventProducer {

    //private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderEventProducer(//KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate,
        KafkaTemplate<String, String> kafkaTemplate
    ) {
        //this.kafkaTemplate = kafkaTemplate;
        this.kafkaTemplate=kafkaTemplate;
    }

    // public void sendOrderCreatedEvent(OrderCreatedEvent event) {
    //     kafkaTemplate.send("order-created", event);
    // }

    public void sendOrderCreatedEvent(String message) {
        kafkaTemplate.send("order-created", message);
    }
}