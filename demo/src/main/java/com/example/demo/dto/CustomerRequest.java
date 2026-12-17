
package com.example.demo.dto;

import com.example.demo.entity.Customer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(

        @NotBlank(message = "Full name is required")
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email format is invalid")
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
