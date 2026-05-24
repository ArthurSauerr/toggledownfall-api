package com.arthur.toggledownfall.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {
    Long id;
    String username;

    public UserResponseDTO(Long id, String username) {
        this.id = id;
        this.username = username;
    }
}
