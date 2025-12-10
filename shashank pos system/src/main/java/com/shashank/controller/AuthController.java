package com.shashank.controller;

import com.shashank.payload.dto.UserDTO;
import com.shashank.payload.response.AuthResponse;
import com.shashank.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signupHandler
            (@RequestBody UserDTO userDTO) {
        return new ResponseEntity<>(authService.signup(userDTO), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginHandler
            (@RequestBody UserDTO userDTO) {
        return new ResponseEntity<>(authService.login(userDTO), HttpStatus.OK);
    }
}
