package com.roadside.customer.dao;
import com.roadside.customer.model.Customer;
import java.util.List;
public interface CustomerDao {
    void save(Customer customer);
    Customer findById(String customerId);
    List<Customer> findAll();
}
