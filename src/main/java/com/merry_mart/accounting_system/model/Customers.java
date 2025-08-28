package com.merry_mart.accounting_system.model;

public class Customers {
    private int customerId;

    public Customers(int customerId, String customerBranchName, String customerName) {
        this.customerId = customerId;
        this.customerBranchName = customerBranchName;
        this.customerName = customerName;
    }

    private String customerName;

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerBranchName() {
        return customerBranchName;
    }

    public void setCustomerBranchName(String customerBranchName) {
        this.customerBranchName = customerBranchName;
    }

    private String customerBranchName;
}
