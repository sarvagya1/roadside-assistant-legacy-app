package com.roadside.customer.service;
import com.roadside.customer.dao.CustomerDao;
import com.roadside.customer.dao.impl.CustomerDaoImpl;
import com.roadside.customer.model.Customer;
import java.util.List;
public class CustomerService {
    private CustomerDao dao = new CustomerDaoImpl();
    public void registerCustomer(Customer customer) { dao.save(customer); }
    public List<Customer> getAllCustomers() { return dao.findAll(); }
}
