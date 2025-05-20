package com.example.webcvtemplate.repository;

import com.example.webcvtemplate.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, String> {
    // Tìm khách hàng theo email hoặc phone nếu cần
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByPhone(String phone);
}
