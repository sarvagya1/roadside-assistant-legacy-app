package com.roadside.customer.model;
public class Customer {
    private String customerId, name, phone;
    public Customer(String customerId, String name, String phone) {
        this.customerId = customerId; this.name = name; this.phone = phone;
    }
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
}
