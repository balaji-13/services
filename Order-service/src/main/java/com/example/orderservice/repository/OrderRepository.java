package com.example.orderservice.repository;

import com.example.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByUserID(Long userID);
    List<Order> findTop3ByUserIDOrderByCreatedAtDesc(Long userID);
    List<Order> findByUserIDAndCreatedAtBetween(Long userID, LocalDateTime fromDate, LocalDateTime toDate);
}
