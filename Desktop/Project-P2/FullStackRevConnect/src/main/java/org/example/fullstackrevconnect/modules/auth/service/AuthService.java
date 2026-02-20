package org.example.fullstackrevconnect.modules.auth.service;

import lombok.RequiredArgsConstructor;
import org.example.fullstackrevconnect.modules.auth.dto.AuthResponse;
import org.example.fullstackrevconnect.modules.auth.dto.LoginRequest;
import org.example.fullstackrevconnect.modules.auth.dto.RegisterRequest;
import org.example.fullstackrevconnect.modules.auth.entity.User;
import org.example.fullstackrevconnect.modules.auth.repository.UserRepository;
import org.example.fullstackrevconnect.common.security.CustomUserDetailsService;
import org.example.fullstackrevconnect.common.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    public void register(RegisterRequest request) {

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_USER")
                .build();

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(request.getUsername());

        String token = jwtUtil.generateToken(userDetails);

        return new AuthResponse(token);
    }
}

