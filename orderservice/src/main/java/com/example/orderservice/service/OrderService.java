package com.example.orderservice.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    public OrderService(OrderRepository orderRepository){
        this.orderRepository=orderRepository;
    }
    
    @Cacheable(value = "orders", key = "#id")
    public Order getOrder(Long id) {
        System.out.println("Fetching from DB...");
        return orderRepository.findById(id).orElse(null);
    }
}
