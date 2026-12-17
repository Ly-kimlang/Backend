package com.example.demo.dto;

import com.example.demo.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest (
        @NotBlank (message = "Full name is required")
        String fullName,

        @NotBlank(message="Email is required")
        @Email(message="Email format is invalid")
        String email,
        String phone
){
    public User toEntity(){
        User user=new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        return user;
    }
}
