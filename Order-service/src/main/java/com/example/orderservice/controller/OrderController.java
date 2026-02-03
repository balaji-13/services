package com.example.orderservice.controller;

import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderRequestDTO;
import com.example.orderservice.service.OrderServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/order")
@AllArgsConstructor
public class OrderController {

    private OrderServiceImpl orderService;

    @PostMapping("/create")
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequestDTO orderRequestDTO) throws Exception {
        return ResponseEntity.ok(orderService.createOrder(orderRequestDTO));
    }

    @GetMapping("/myOrders/{userID}")
    public ResponseEntity<Optional<List<Order>>> viewMyOrders(@PathVariable Long userID){
        return ResponseEntity.ok(orderService.viewMyOrders(userID));
    }

    @GetMapping("/last-3/{userID}")
    public ResponseEntity<Optional<List<Order>>> viewMyLast3Orders(@PathVariable Long userID){
        return ResponseEntity.ok(orderService.viewMyLast3Orders(userID));
    }

    @GetMapping("/date-range/{userID}")
    public ResponseEntity<Optional<List<Order>>> viewByDateRange
            (@PathVariable Long userID, @RequestParam LocalDateTime fromDate,
             @RequestParam LocalDateTime toDate){
        return ResponseEntity.ok(orderService.viewByDateRange(userID, fromDate, toDate));
    }

    @GetMapping("/allOrders")
    public ResponseEntity<Optional<List<Order>>> viewAllOrders(){
        return ResponseEntity.ok(orderService.viewAllOrders());
    }
}
