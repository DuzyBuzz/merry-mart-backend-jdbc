package com.merry_mart.accounting_system.controller;

import com.merry_mart.accounting_system.dto.UserRequest;
import com.merry_mart.accounting_system.dto.UserResponse;
import com.merry_mart.accounting_system.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    /**
     * GET http://localhost:8080/api/users
     */
    @GetMapping
    public List<UserResponse> getAllUsers() {
        return service.getAllUsers();
    }
    @PostMapping
    public void createUser(@RequestBody UserRequest request) {
        service.createUser(request);
    }
    @PutMapping("/{id}")
    public void updateUser(
            @PathVariable Long id,
            @RequestBody UserRequest request
    ) {
        service.updateUser(id, request);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
    }

}
