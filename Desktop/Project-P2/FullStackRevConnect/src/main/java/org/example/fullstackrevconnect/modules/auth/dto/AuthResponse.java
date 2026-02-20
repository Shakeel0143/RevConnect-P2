package org.example.fullstackrevconnect.modules.auth.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse
{
    private String token;
}
