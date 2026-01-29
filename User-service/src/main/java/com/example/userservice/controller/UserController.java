package com.example.userservice.controller;

import com.example.userservice.entity.User;
import com.example.userservice.service.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final UserServiceImpl userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user){
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping("/{userID}")
    public ResponseEntity<User> findUserByID(@PathVariable Long userID){
        return ResponseEntity.ok(userService.getUserByID(userID));
    }

    @GetMapping("/findByName/{username}")
    public ResponseEntity<User> findUserByUsername(@PathVariable String username){
        return ResponseEntity.ok(userService.getUserByName(username));
    }

    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> findAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
