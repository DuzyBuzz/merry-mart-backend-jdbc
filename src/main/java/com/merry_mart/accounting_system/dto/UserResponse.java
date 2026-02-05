package com.merry_mart.accounting_system.dto;

import java.util.Date;

/**
 * What the frontend receives
 */
public record UserResponse(
        Long userId,
        String firstName,
        String lastName,
        String userName,
        String password,
        String position,
        String role,
        Date createdAt
) {}
