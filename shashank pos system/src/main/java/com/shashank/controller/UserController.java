package com.shashank.controller;

import com.shashank.mapper.UserMapper;
import com.shashank.model.User;
import com.shashank.payload.dto.UserDTO;
import com.shashank.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserDTO> getUserProfile(@RequestHeader("Authorization")
                                                  String token) {
        User userFromJwtToken = userService.getUserFromJwtToken(token);
        return ResponseEntity.ok(UserMapper.toDTO(userFromJwtToken));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@RequestHeader("Authorization")
                                               String token,
                                               @PathVariable Long id) {
        User userById = userService.getUserById(id);
        if (Objects.isNull(userById)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(UserMapper.toDTO(userById));
    }
}
