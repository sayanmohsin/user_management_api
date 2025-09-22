package com.sayanmohsin.user_management_api.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {
    private Long id;
    private String username;

    public UserResponseDTO() {} // No-args constructor

    public UserResponseDTO(Long id, String username) {
        this.id = id;
        this.username = username;
    }
}