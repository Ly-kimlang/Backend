package com.example.demo.dto;

import com.example.demo.entity.User;
public record UserResponse (
    Integer id,
    String fullName,
    String email,
    String phone
){
    public static UserResponse toUserEntity(User user){
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}

