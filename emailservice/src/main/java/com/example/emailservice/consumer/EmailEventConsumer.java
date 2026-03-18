package com.example.emailservice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.emailservice.dto.OrderCreatedEventDTO;

@Service
public class EmailEventConsumer {

    @KafkaListener(topics = "order-created", groupId = "email-group")
    public void consume(String message) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.readValue(message, String.class);
        OrderCreatedEventDTO event = mapper.readValue(json, OrderCreatedEventDTO.class);

        System.out.println("Sending email for orderId=" + event.getOrderId() + ", item=" + event.getItem());
    }
}