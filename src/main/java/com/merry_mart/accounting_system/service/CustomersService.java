package com.merry_mart.accounting_system.service;

import com.merry_mart.accounting_system.model.Customers;
import com.merry_mart.accounting_system.repository.CustomersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomersService {

    @Autowired
    private CustomersRepository repository;

    // Add customer with duplicate name check
    public int addCustomer(Customers customer) {
        if (repository.existsByName(customer.getCustomerName())) {
            throw new IllegalArgumentException("Customer name already exists: " + customer.getCustomerName());
        }
        return repository.save(customer);
    }

    public List<Customers> getAllCustomers() {
        return repository.findAll();
    }

    public Customers getCustomerById(int id) {
        return repository.findById(id);
    }

    public int updateCustomer(Customers customer) {
        return repository.update(customer);
    }

    public int deleteCustomer(int id) {
        return repository.deleteById(id);
    }
}
