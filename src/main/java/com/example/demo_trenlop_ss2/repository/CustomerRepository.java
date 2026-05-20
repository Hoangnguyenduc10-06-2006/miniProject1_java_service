package com.example.demo_trenlop_ss2.repository;

import com.example.demo_trenlop_ss2.model.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findCustomersByCustomerNameContaining(String customerName);
}
