package org.example.fullstackrevconnect.modules.auth.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequest {

    private String bio;
    private String profileImage;
}

