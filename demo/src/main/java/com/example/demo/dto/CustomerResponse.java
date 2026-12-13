package com.example.demo.dto;

import com.example.demo.entity.Customer;

public record CustomerResponse(
        Long id,
        String fullName,
        String email,
        String phone
) {
    public static CustomerResponse toCustomerEntity(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}