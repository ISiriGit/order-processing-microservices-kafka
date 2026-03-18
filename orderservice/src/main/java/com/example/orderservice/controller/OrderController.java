package com.example.orderservice.controller;

import com.example.orderservice.event.OrderCreatedEvent;
import com.example.orderservice.model.Order;
import com.example.orderservice.producer.OrderEventProducer;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private OrderEventProducer orderEventProducer;
    private OrderService orderService;
    
    public OrderController(OrderRepository orderRepository,OrderEventProducer orderEventProducer,OrderService orderService) {
        this.orderRepository = orderRepository;
        this.orderEventProducer =orderEventProducer;
        this.orderService=orderService;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        Order savedOrder = orderRepository.save(order);

        // // Create event
        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getId(),
                savedOrder.getItem(),
                savedOrder.getQuantity()       
             );

        // // Publish to Kafka
        ObjectMapper mapper = new ObjectMapper();
        try{
        String eventJson = mapper.writeValueAsString(event);        
        orderEventProducer.sendOrderCreatedEvent(eventJson);
        }catch(Exception e){
            e.printStackTrace();
        }
        return savedOrder;
    }

    @GetMapping
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }
}