package com.crm.crm.customer.service;

import com.crm.crm.customer.entity.Customer;

import com.crm.crm.customer.repositroy.CustomerRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@Service

public class CustomerServices {

    @Autowired
    CustomerRepositroy customerRepositroy;

    //Create Customer //
    public Customer createCustomer(Customer customer)
    {

        return customerRepositroy.save(customer);
    }

    public List<Customer> getAllCustomer()
    {
        return customerRepositroy.findAll();   // ✅ CORRECT
    }

    public Customer getCustomerById(Long id)
    {
        return customerRepositroy.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

    }

    public List<Customer> getAllActiveCustomer()
    {
        return customerRepositroy.findByIsActiveTrue();
    }

    public Customer updateCustomer(Long id, Customer customerDetails)
    {


        Customer customer = customerRepositroy.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        // Email duplicate check (only if changed)
        if (!customer.getEmail().equals(customerDetails.getEmail())) {
            if (customerRepositroy.existsByEmail(customerDetails.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
        }

        if (!customerDetails.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new RuntimeException("Invalid email format");
        }

        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setEmail(customerDetails.getEmail());
        customer.setDateOfBirth(customerDetails.getDateOfBirth());
        customer.setRegistrationDate(customerDetails.getRegistrationDate());
        customer.setIsActive(customerDetails.getIsActive());

        return customerRepositroy.save(customer);
    }




}
