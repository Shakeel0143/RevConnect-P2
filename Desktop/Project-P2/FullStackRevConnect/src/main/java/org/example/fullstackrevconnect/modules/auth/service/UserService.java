package org.example.fullstackrevconnect.modules.auth.service;

import lombok.RequiredArgsConstructor;
import org.example.fullstackrevconnect.modules.auth.dto.UpdateUserRequest;
import org.example.fullstackrevconnect.modules.auth.dto.UserResponse;
import org.example.fullstackrevconnect.modules.auth.entity.User;
import org.example.fullstackrevconnect.modules.auth.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getProfile(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .bio(user.getBio())
                .profileImage(user.getProfileImage())
                .build();
    }

    public UserResponse updateProfile(String username,
                                      UpdateUserRequest request) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBio(request.getBio());
        user.setProfileImage(request.getProfileImage());

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .bio(user.getBio())
                .profileImage(user.getProfileImage())
                .build();
    }
}

