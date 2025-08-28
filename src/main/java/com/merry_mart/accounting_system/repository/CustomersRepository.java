package com.merry_mart.accounting_system.repository;

import com.merry_mart.accounting_system.model.Customers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CustomersRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate; // Spring's JDBC helper

    // RowMapper: Converts each row from SQL result into a Customers object
    private static class CustomersRowMapper implements RowMapper<Customers> {
        @Override
        public Customers mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Customers(
                    rs.getInt("customer_id"),
                    rs.getString("customer_branch_name"),
                    rs.getString("customer_name")
            );
        }
    }

    // Insert new customer
    public int save(Customers customer) {
        String sql = "INSERT INTO customers (customer_name, customer_branch_name) VALUES (?, ?)";
        return jdbcTemplate.update(sql, customer.getCustomerName(), customer.getCustomerBranchName());
    }

    // Get all customers
    public List<Customers> findAll() {
        String sql = "SELECT * FROM customers";
        return jdbcTemplate.query(sql, new CustomersRowMapper());
    }

    // Get a customer by ID
    public Customers findById(int id) {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";
        return jdbcTemplate.queryForObject(sql, new CustomersRowMapper(), id);
    }

    // Update customer
    public int update(Customers customer) {
        String sql = "UPDATE customers SET customer_name = ?, customer_branch_name = ? WHERE customer_id = ?";
        return jdbcTemplate.update(sql,
                customer.getCustomerName(),
                customer.getCustomerBranchName(),
                customer.getCustomerId());
    }

    // Delete customer
    public int deleteById(int id) {
        String sql = "DELETE FROM customers WHERE customer_id = ?";
        return jdbcTemplate.update(sql, id);
    }
    // Check if a customer name already exists
    public boolean existsByName(String customerName) {
        String sql = "SELECT COUNT(*) FROM customers WHERE customer_name = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, customerName.trim());
        return count != null && count > 0;
    }
}
