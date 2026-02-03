package com.example.orderservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderID;

    @Column(nullable = false)
    private Long userID;

    @ManyToMany
    @JoinTable(
            name = "order_products",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Product> products = new ArrayList<>();

    private BigDecimal totalAmount;

    private LocalDateTime createdAt;

    private OrderStatus orderStatus = OrderStatus.PENDING;

//    @PrePersist
//    public void onCreate(){
//        this.createdAt = LocalDateTime.now();
//        this.totalAmount = orderItems.stream()
//                .map(item -> item.getPrice().
//                        multiply(BigDecimal.valueOf(item.getProductQuantity())))
//                .reduce(BigDecimal.ZERO, BigDecimal::add);
//    }

}
