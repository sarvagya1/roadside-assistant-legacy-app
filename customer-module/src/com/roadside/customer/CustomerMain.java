package com.roadside.customer;
import com.roadside.customer.model.Customer;
import com.roadside.customer.service.CustomerService;
public class CustomerMain {
    public static void main(String[] args) {
        CustomerService service = new CustomerService();
        service.registerCustomer(new Customer("C001", "John Doe", "9999999999"));
        System.out.println("Registered Customers: " + service.getAllCustomers().size());
    }
}
