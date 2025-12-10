package com.shashank.mapper;

import com.shashank.model.User;
import com.shashank.payload.dto.UserDTO;

public class UserMapper {
    public static UserDTO toDTO(User newUser) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(newUser.getId());
        userDTO.setFullName(newUser.getFullName());
        userDTO.setPassword(newUser.getPassword());
        userDTO.setEmail(newUser.getEmail());
        userDTO.setPhone(newUser.getPhone());
        userDTO.setRole(newUser.getRole());
        userDTO.setCreatedAt(newUser.getCreatedAt());
        userDTO.setUpdatedAt(newUser.getUpdatedAt());
        userDTO.setLastLogin(newUser.getLastLogin());
        return userDTO;
    }
}
