package com.roadside.customer.service;

import com.roadside.customer.dto.CustomerRequest;
import com.roadside.customer.dto.CustomerResponse;
import com.roadside.customer.model.Customer;
import com.roadside.customer.repository.CustomerRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public CustomerResponse registerCustomer(CustomerRequest request) {
        var customer = new Customer(request.customerId(), request.name(), request.phone());
        customerRepository.save(customer);
        return mapToResponse(customer);
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @CircuitBreaker(name = "default")
    @Retry(name = "default")
    public Optional<CustomerResponse> getCustomerById(String customerId) {
        return customerRepository.findByCustomerId(customerId)
                .map(this::mapToResponse);
    }

    private CustomerResponse mapToResponse(Customer customer) {
        return new CustomerResponse(
                customer.getCustomerId(),
                customer.getName(),
                customer.getPhone()
        );
    }
}
