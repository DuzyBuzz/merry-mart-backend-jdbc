package com.merry_mart.accounting_system.dto;

public record LoginRequest(
        String userName,
        String password
) {}
