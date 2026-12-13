package com.example.demo.dto;

import com.example.demo.entity.Customer;

public record CustomerRequest(
        String fullName,
        String email,
        String phone
) {
    public Customer toEntity() {
        Customer customer = new Customer();
        customer.setFullName(fullName);
        customer.setEmail(email);
        customer.setPhone(phone);
        return customer;
    }
}