package com.roadside.customer.dao.impl;
import com.roadside.customer.dao.CustomerDao;
import com.roadside.customer.model.Customer;
import java.util.*;
public class CustomerDaoImpl implements CustomerDao {
    private static final List<Customer> STORE = new ArrayList<Customer>();
    public void save(Customer customer) { STORE.add(customer); }
    public Customer findById(String customerId) {
        for (Customer c : STORE) if (c.getCustomerId().equals(customerId)) return c;
        return null;
    }
    public List<Customer> findAll() { return new ArrayList<Customer>(STORE); }
}
