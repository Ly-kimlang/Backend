
package com.example.demo.Controller;

import com.example.demo.dto.CustomerRequest;
import com.example.demo.dto.CustomerResponse;
import com.example.demo.Service.CustomerService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Create Customer
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse saveCustomer(
            @Valid @RequestBody CustomerRequest customerRequest) {

        return customerService.saveCustomer(customerRequest);
    }

    // Get All Customers
    @GetMapping
    public List<CustomerResponse> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Get Customer By ID
    @GetMapping("/{id}")
    public CustomerResponse getCustomerById(
            @PathVariable("id") long id) {

        return customerService.getCustomerById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found: " + id
                ));
    }

    // Update Customer
    @PutMapping("/{id}")
    public CustomerResponse updateCustomer(
            @PathVariable("id") long id,
            @Valid @RequestBody CustomerRequest customerRequest) {

        return customerService.updateCustomer(id, customerRequest);
    }

    // Delete Customer
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(
            @PathVariable("id") long id) {

        customerService.deleteCustomer(id);
    }
}
