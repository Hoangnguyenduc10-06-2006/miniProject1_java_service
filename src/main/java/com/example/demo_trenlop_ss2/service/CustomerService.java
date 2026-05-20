package com.example.demo_trenlop_ss2.service;

import com.example.demo_trenlop_ss2.model.entity.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> getAll();
    Customer addCustomer(Customer customer);
    Customer updateCustomer(Long id,Customer customer);
    boolean deleteCustomer(Long id );
    List<Customer> findAllByName(String Name);
    Customer findById(Long id);
}
