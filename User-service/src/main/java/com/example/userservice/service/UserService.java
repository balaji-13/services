package com.example.userservice.service;

import com.example.userservice.entity.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserByID(Long userID);
    List<User> getAllUsers();
}
