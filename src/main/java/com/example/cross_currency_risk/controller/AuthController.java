package com.example.cross_currency_risk.controller;


import com.example.cross_currency_risk.domain.User;
import com.example.cross_currency_risk.security.JwtUtil;
import com.example.cross_currency_risk.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;


    public AuthController(UserService userService,JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil=jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> req) {
        User user = userService.register(
                req.get("name"),
                req.get("email"),
                req.get("password"),
                req.get("role")
        );

        return ResponseEntity.ok(Map.of(
                "id", user.getId(),
                "email", user.getEmail(),
                "role", user.getRole().getName()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {

        User user = userService.login(req.get("email"), req.get("password"));

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().getName()
        );

        return ResponseEntity.ok(Map.of(
                "token", token,
                "role", user.getRole().getName()
        ));
    }

}
