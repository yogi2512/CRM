package com.crm.crm.customer.repositroy;

import com.crm.crm.customer.entity.Customer;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepositroy extends JpaRepository<Customer, Long> {

    List<Customer> findByIsActiveTrue();
    boolean existsByEmail(String email);

}