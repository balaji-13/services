package com.example.authservice.controller;

import com.example.authservice.entity.AuthRequest;
import com.example.authservice.entity.AuthResponse;
import com.example.authservice.entity.UserDTO;
import com.example.authservice.feign.UserServiceClient;
import com.example.authservice.utility.JWTUtil;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final JWTUtil jwtUtil;
    private final UserServiceClient userServiceClient;
//    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
        System.out.println("In login");
        UserDTO user = userServiceClient.getUserByUsername(request.getUsername());
        System.out.println("Username: "+user.getUserName());
        System.out.println("Password: "+user.getPassword());
        System.out.println("Password: "+request.getPassword());
        if (!user.getPassword().equals(request.getPassword())){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = jwtUtil.generateToken(request.getUsername(),
                user.getRole() != null ? user.getRole() : "USER");
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
