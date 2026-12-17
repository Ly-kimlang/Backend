
package com.example.demo.Service;

import com.example.demo.dto.CustomerRequest;
import com.example.demo.dto.CustomerResponse;
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse saveCustomer(CustomerRequest request) {
        Customer customer = request.toEntity();
        return CustomerResponse.toCustomerEntity(
                customerRepository.save(customer)
        );
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::toCustomerEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<CustomerResponse> getCustomerById(long id) {
        return customerRepository.findById(id)
                .map(CustomerResponse::toCustomerEntity);
    }

    @Transactional
    public CustomerResponse updateCustomer(long id, CustomerRequest request) {
        Customer existingCustomer = findCustomerOrThrow(id);

        existingCustomer.setFullName(request.fullName());
        existingCustomer.setEmail(request.email());
        existingCustomer.setPhone(request.phone());

        return CustomerResponse.toCustomerEntity(
                customerRepository.save(existingCustomer)
        );
    }

    @Transactional
    public void deleteCustomer(long id) {
        Customer existingCustomer = findCustomerOrThrow(id);
        customerRepository.delete(existingCustomer);
    }

    private Customer findCustomerOrThrow(long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found: " + id
                ));
    }
}
