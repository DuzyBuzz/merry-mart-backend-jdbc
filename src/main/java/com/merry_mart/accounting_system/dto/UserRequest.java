package com.merry_mart.accounting_system.dto;

public record UserRequest(
        String firstName,
        String lastName,
        String position,
        String userName,
        String password,
        String role
) {}
