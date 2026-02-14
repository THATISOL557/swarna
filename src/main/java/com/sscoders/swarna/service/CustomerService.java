package com.sscoders.swarna.service;

import com.sscoders.swarna.model.Country;
import com.sscoders.swarna.model.Customer;

import java.util.List;

public interface CustomerService {
    public Customer saveCustomer(Customer customer);
    public List<Customer> getAllCustomers();

}
