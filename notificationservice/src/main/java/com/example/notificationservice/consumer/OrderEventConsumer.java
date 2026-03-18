package com.example.notificationservice.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.notificationservice.dto.OrderCreatedEventDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OrderEventConsumer {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @KafkaListener(topics = "order-created", groupId = "notification-group")
    public void consume(String message, ConsumerRecord<String, String> record) throws Exception {

        jdbcTemplate.update(
            "INSERT INTO order_events(topic, partition_no, offset_value, key_value, value_text) VALUES (?, ?, ?, ?, ?)",
            record.topic(), record.partition(), record.offset(), record.key(), message
        );
    
        ObjectMapper mapper = new ObjectMapper();
        try{
            System.out.println("Raw message "+ message);
            String json = mapper.readValue(message, String.class);

            OrderCreatedEventDTO event =
                mapper.readValue(json, OrderCreatedEventDTO.class);

            System.out.println("Order received "+event.getOrderId()+event.getItem());
        }catch(Exception e){
            // Exception will be handled by DefaultErrorHandler configured in KafkaConsumerConfig
            System.err.println("Failed to process message: " + message);
            throw new RuntimeException(e);
        }
    }
}