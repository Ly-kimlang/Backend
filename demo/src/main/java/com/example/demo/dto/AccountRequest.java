package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record AccountRequest(
        @NotBlank(message = "Account name is required")
        String accountName,

        @NotNull(message = "Balance is required")
        BigDecimal balance
) {}