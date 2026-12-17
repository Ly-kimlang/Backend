
package com.example.demo.Service;

import com.example.demo.AppUser;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.repository.AppUserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegisterRequest request) {

        if (appUserRepository.existsByUsername(
                request.getUsername())) {

            throw new RuntimeException("Username already exists!");
        }

        AppUser user = new AppUser();

        user.setUsername(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole("USER");

        appUserRepository.save(user);

        return "User registered successfully!";
    }
}
