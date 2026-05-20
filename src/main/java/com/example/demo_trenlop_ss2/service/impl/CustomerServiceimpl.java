package com.example.demo_trenlop_ss2.service.impl;

import com.example.demo_trenlop_ss2.model.entity.Customer;
import com.example.demo_trenlop_ss2.repository.CustomerRepository;
import com.example.demo_trenlop_ss2.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CustomerServiceimpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {
        customerRepository.findById(id).orElseThrow(()-> new NoSuchElementException("không tìm thấy id"));
        customer.setCustomerId(id);

        return   customerRepository.save(customer);
    }

    @Override
    public boolean deleteCustomer(Long id) {
        customerRepository.findById(id).orElseThrow(()-> new NoSuchElementException("không tìm thấy id"));
        customerRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Customer> findAllByName(String Name) {
        return customerRepository.findCustomersByCustomerNameContaining(Name);
    }

    @Override
    public Customer findById(Long id) {
        return customerRepository.findById(id).orElseThrow(()-> new NoSuchElementException("không tìm thấy id"));
    }
}
