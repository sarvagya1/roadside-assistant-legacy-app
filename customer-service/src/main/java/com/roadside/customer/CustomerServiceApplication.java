package com.roadside.customer;

import com.roadside.customer.dto.CustomerRequest;
import com.roadside.customer.dto.CustomerResponse;
import com.roadside.customer.service.CustomerService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    public Function<CustomerRequest, CustomerResponse> registerCustomer(CustomerService customerService) {
        return customerService::registerCustomer;
    }

    @Bean
    public Supplier<List<CustomerResponse>> getAllCustomers(CustomerService customerService) {
        return customerService::getAllCustomers;
    }
}
