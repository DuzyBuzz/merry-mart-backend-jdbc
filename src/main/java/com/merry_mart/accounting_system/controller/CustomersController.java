package com.merry_mart.accounting_system.controller;

import com.merry_mart.accounting_system.model.Customers;
import com.merry_mart.accounting_system.service.CustomersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers") // Base URL for customers
public class CustomersController {

    private final CustomersService service;

    public CustomersController(CustomersService service) {
        this.service = service;
    }

    // ------------------ CREATE ------------------
    @PostMapping
    public ResponseEntity<Customers> createCustomer(@RequestBody Customers customer) {
        int rows = service.addCustomer(customer);
        if (rows > 0) {
            return ResponseEntity.ok(customer); // return the created customer
        } else {
            return ResponseEntity.badRequest().build(); // if insert fails
        }
    }

    // ------------------ READ ------------------
    @GetMapping
    public ResponseEntity<List<Customers>> getAllCustomers() {
        return ResponseEntity.ok(service.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customers> getCustomerById(@PathVariable int id) {
        Customers customer = service.getCustomerById(id);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ------------------ UPDATE ------------------
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCustomer(@PathVariable int id, @RequestBody Customers customer) {
        customer.setCustomerId(id); // make sure ID is correct
        int rows = service.updateCustomer(customer);
        if (rows > 0) {
            return ResponseEntity.ok("Customer with ID " + id + " updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ------------------ DELETE ------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable int id) {
        int rows = service.deleteCustomer(id);
        if (rows > 0) {
            return ResponseEntity.ok("Customer with ID " + id + " deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
