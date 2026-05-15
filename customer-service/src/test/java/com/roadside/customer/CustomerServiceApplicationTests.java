package com.roadside.customer;

import com.roadside.customer.dto.CustomerRequest;
import com.roadside.customer.dto.CustomerResponse;
import com.roadside.customer.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CustomerServiceApplicationTests {

    @Autowired
    private CustomerService customerService;

    @Test
    void contextLoads() {
    }

    @Test
    void testRegisterAndRetrieveCustomer() {
        var request = new CustomerRequest("C001", "John Doe", "9999999999");
        CustomerResponse response = customerService.registerCustomer(request);

        assertEquals("C001", response.customerId());
        assertEquals("John Doe", response.name());
        assertEquals("9999999999", response.phone());

        List<CustomerResponse> all = customerService.getAllCustomers();
        assertFalse(all.isEmpty());
    }

    @Test
    void testGetCustomerById() {
        var request = new CustomerRequest("C002", "Jane Smith", "8888888888");
        customerService.registerCustomer(request);

        var result = customerService.getCustomerById("C002");
        assertTrue(result.isPresent());
        assertEquals("Jane Smith", result.get().name());
    }
}
