package com.example.authservice.feign;

import com.example.authservice.entity.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "User-service", url = "http://localhost:8082")
public interface UserServiceClient {

    @GetMapping("/users/findByName/{username}")
    UserDTO getUserByUsername(@PathVariable String username);
}
