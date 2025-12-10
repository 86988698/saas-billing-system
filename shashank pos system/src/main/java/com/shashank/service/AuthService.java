package com.shashank.service;

import com.shashank.payload.dto.UserDTO;
import com.shashank.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse signup(UserDTO userDTO);

    AuthResponse login(UserDTO userDTO);
}
