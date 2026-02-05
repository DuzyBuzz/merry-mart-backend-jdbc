package com.merry_mart.accounting_system.dto;

public record LoginResponse(
        Long userId,
        String firstName,
        String lastName,
        String userName,
        String role
) {}
