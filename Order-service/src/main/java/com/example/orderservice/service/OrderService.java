package com.example.orderservice.service;

import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderRequestDTO;
import com.example.orderservice.entity.Product;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order createOrder(OrderRequestDTO orderRequestDTO);
    Optional<List<Order>> viewMyOrders(Long userID);
    Optional<List<Order>> viewMyLast3Orders(Long userID);
    Optional<List<Order>> viewByDateRange(Long userID, LocalDateTime fromDate, LocalDateTime toDate);
    Optional<List<Order>> viewAllOrders(); // Admin only

    Product createProduct(Product product);
}
