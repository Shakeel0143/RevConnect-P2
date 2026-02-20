package org.example.fullstackrevconnect.modules.auth.controller;

import lombok.RequiredArgsConstructor;

import org.example.fullstackrevconnect.modules.auth.dto.UpdateUserRequest;
import org.example.fullstackrevconnect.modules.auth.dto.UserResponse;
import org.example.fullstackrevconnect.modules.auth.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMyProfile(
            Authentication authentication) {

        String username = authentication.getName();
        return ResponseEntity.ok(userService.getProfile(username));
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponse> updateProfile(
            Authentication authentication,
            @RequestBody UpdateUserRequest request) {

        String username = authentication.getName();
        return ResponseEntity.ok(
                userService.updateProfile(username, request));
    }

}

