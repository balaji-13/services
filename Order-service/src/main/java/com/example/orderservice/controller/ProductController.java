package com.example.orderservice.controller;

import com.example.orderservice.entity.Product;
import com.example.orderservice.service.OrderServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
@AllArgsConstructor
public class ProductController {

    private final OrderServiceImpl orderService;

    @PostMapping("/")
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        return ResponseEntity.ok(orderService.createProduct(product));
    }
}
