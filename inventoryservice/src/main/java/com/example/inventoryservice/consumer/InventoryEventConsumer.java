package com.example.inventoryservice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.inventoryservice.dto.OrderCreatedEventDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class InventoryEventConsumer {

    @KafkaListener(topics = "order-created", groupId = "inventory-group")
    public void consume(String message) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        String json=mapper.readValue(message,String.class);
        OrderCreatedEventDTO event = mapper.readValue(json, OrderCreatedEventDTO.class);

        System.out.println("Inventory updated for orderId=" + event.getOrderId() + ", item=" + event.getItem() + ", qty=" + event.getQuantity());
        // You can subtract stock from DB here
    }
}