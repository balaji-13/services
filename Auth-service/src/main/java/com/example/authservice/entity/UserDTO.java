package com.example.authservice.entity;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String userName;
    private String password;
    private String role;
}
