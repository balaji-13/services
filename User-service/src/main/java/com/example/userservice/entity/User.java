package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userID;

    @Column(nullable = false)
    private String userName;

    @Column(nullable = false, unique = true)
    private String emailID;

    @Column(unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String password;
}
