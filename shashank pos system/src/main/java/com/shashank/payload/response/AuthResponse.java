package com.shashank.payload.response;

import com.shashank.payload.dto.UserDTO;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwt;
    private String message;
    private UserDTO user;
}
