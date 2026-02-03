package com.example.orderservice.service;

import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderRequestDTO;
import com.example.orderservice.entity.Product;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @SneakyThrows
    @Override
    public Order createOrder(OrderRequestDTO orderRequestDTO) {
        List<Product> products = productRepository.findAllById(orderRequestDTO.getProductIDs());
        if(products.size() != orderRequestDTO.getProductIDs().size()){
            throw new Exception("One or more products not found");
        }
        Order order = new Order();
        order.setUserID(orderRequestDTO.getUserID());
        order.setProducts(products);
        BigDecimal totalAmount = products.stream().map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(totalAmount);
        order.setCreatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    @Override
    public Optional<List<Order>> viewMyOrders(Long userID) {
        return Optional.ofNullable(orderRepository.findByUserID(userID));
    }

    @Override
    public Optional<List<Order>> viewMyLast3Orders(Long userID) {
        return Optional.ofNullable(orderRepository.findTop3ByUserIDOrderByCreatedAtDesc(userID));
    }

    @Override
    public Optional<List<Order>> viewByDateRange(Long userID, LocalDateTime fromDate,
                                                 LocalDateTime toDate) {
        return Optional.ofNullable(
                orderRepository.findByUserIDAndCreatedAtBetween(userID, fromDate, toDate));
    }

    @Override
    public Optional<List<Order>> viewAllOrders() {
        return Optional.of(orderRepository.findAll());
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
}
