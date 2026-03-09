package com.crm.crm.customer.controller;

import com.crm.crm.customer.entity.Customer;
import com.crm.crm.customer.repositroy.CustomerRepositroy;
import  com.crm.crm.customer.service.CustomerServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")

public class CustomerController {

    @Autowired
    CustomerServices customerService;
    CustomerRepositroy customerRepositroy;

    @PostMapping("/saveCustomer")

    public Customer crateCustomer (@RequestBody Customer customer)
    {
        return customerService.createCustomer(customer);
    }

    @GetMapping("/activeCustomer")
    public List<Customer> getActiveCustomers() {
        return customerService.getAllActiveCustomer();
    }

    //get customer
    @GetMapping("/getAllCustomer")
    public List<Customer> getAllCustomer()
    {

        return customerService.getAllCustomer();
    }

//    //get customer by id
//    @GetMapping("/getCustomerById/{id}")
//    public Customer getCustomerId(@PathVariable Long id)
//    {
//        return customerService.getCustomerById(id);   // ✅ passing id correctly
//    }

    //get customer by id
    @GetMapping("/getCustomer/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);   // ✅ passing id correctly
    }

    //get active customer
    @GetMapping("/getAllActiveCustomer")
    public List<Customer> getAllActiveCustomer()
    {

        return customerService.getAllActiveCustomer();
    }

    //update
    @PutMapping("/updateCustomer/{id}")
    public Customer updateCustomer(@PathVariable Long id,
                                 @RequestBody Customer customer) {

        return customerService.updateCustomer(id, customer);
    }

}
