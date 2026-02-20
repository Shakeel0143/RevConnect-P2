package org.example.fullstackrevconnect.modules.auth.controller;

import lombok.RequiredArgsConstructor;
import org.example.fullstackrevconnect.modules.auth.dto.AuthResponse;
import org.example.fullstackrevconnect.modules.auth.dto.LoginRequest;
import org.example.fullstackrevconnect.modules.auth.dto.RegisterRequest;
import org.example.fullstackrevconnect.modules.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

        authService.register(request);

        return ResponseEntity.ok().body(
                Map.of("message", "User registered successfully")
        );
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }
}

