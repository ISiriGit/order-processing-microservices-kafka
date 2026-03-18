package com.example.notificationservice.event;

import lombok.Data;

@Data
public class OrderCreatedEvent {
    private Long orderId;
    private String item;
    private int quantity;
}