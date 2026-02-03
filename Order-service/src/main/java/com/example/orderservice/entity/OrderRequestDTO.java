package com.example.orderservice.entity;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {
    private Long userID;
    private List<Long> productIDs;
}
