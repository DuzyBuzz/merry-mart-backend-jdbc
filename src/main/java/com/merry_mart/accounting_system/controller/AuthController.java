package com.merry_mart.accounting_system.controller;

import com.merry_mart.accounting_system.dto.LoginRequest;
import com.merry_mart.accounting_system.dto.LoginResponse;
import com.merry_mart.accounting_system.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * POST http://localhost:8080/api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        LoginResponse user = userService.login(
                request.userName(),
                request.password()
        );

        if (user == null) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }

        return ResponseEntity.ok(user);
    }
}
