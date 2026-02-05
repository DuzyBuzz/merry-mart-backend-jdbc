package com.merry_mart.accounting_system.service;

import com.merry_mart.accounting_system.dto.LoginResponse;
import com.merry_mart.accounting_system.dto.UserRequest;
import com.merry_mart.accounting_system.dto.UserResponse;
import com.merry_mart.accounting_system.model.Users;
import com.merry_mart.accounting_system.repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UsersRepository repo;

    public UserService(UsersRepository repo) {
        this.repo = repo;
    }

    /** Get ALL users */
    public List<UserResponse> getAllUsers() {
        return repo.findAll().stream()
                .map(u -> new UserResponse(
                        u.getUserId(),
                        u.getFirstName(),
                        u.getLastName(),
                        u.getUserName(),
                        u.getPassword(),
                        u.getPosition(),
                        u.getRole(),
                        u.getCreatedAt()
                ))
                .toList();
    }
    public LoginResponse login(String username, String password) {

        Users user = repo.findByUsernameAndPassword(username, password);

        if (user == null) {
            return null;
        }

        return new LoginResponse(
                user.getUserId(),
                user.getFirstName(),
                user.getLastName(),
                user.getUserName(),
                user.getRole()
        );
    }
    public void createUser(UserRequest req) {
        Users u = new Users();
        u.setFirstName(req.firstName());
        u.setLastName(req.lastName());
        u.setUserName(req.userName());
        u.setPassword(req.password());
        u.setPosition(req.position());
        u.setRole(req.role());

        repo.insert(u);
    }
    public void updateUser(Long id, UserRequest req) {
        Users u = new Users();
        u.setFirstName(req.firstName());
        u.setLastName(req.lastName());
        u.setUserName(req.userName());
        u.setPassword(req.password());
        u.setPosition(req.position());
        u.setRole(req.role());

        repo.update(id, u);
    }
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }


}
