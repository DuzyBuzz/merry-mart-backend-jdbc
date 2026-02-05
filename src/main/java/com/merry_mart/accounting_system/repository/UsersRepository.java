package com.merry_mart.accounting_system.repository;

import com.merry_mart.accounting_system.model.Users;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UsersRepository {

    private final JdbcTemplate jdbc;

    public UsersRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Users> mapper = (rs, rowNum) -> {
        Users u = new Users();
        u.setUserId(rs.getLong("user_id"));      // ✅ INT → Long
        u.setFirstName(rs.getString("first_name"));
        u.setLastName(rs.getString("last_name"));
        u.setPosition(rs.getString("position"));
        u.setUserName(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setRole(rs.getString("role"));
        u.setCreatedAt(rs.getDate("created_at"));
        return u;
    };

    /** SELECT * FROM users */
    public List<Users> findAll() {
        String sql = "SELECT * FROM users";
        return jdbc.query(sql, mapper);
    }
    public Users findByUsernameAndPassword(String username, String password) {

        String sql = """
        SELECT * FROM users
        WHERE username = ? AND password = ?
    """;

        try {
            return jdbc.queryForObject(sql, mapper, username, password);
        } catch (Exception e) {
            return null;
        }
    }
        public List<Users> searchUsers(String keyword) {
            String sql = """
            SELECT user_id, username, first_name, last_name, role, status
            FROM users
            WHERE username LIKE ?
               OR first_name LIKE ?
               OR last_name LIKE ?
            ORDER BY last_name, first_name
            LIMIT 50
        """;

            String search = "%" + keyword + "%";
            return jdbc.query(sql, mapper, search, search, search);
        }


    public int insert(Users u) {
        String sql = """
        INSERT INTO users
        (first_name, last_name, username, password, position, role, created_at)
        VALUES (?, ?, ?, ?, ?, ?, NOW())
    """;

        return jdbc.update(
                sql,
                u.getFirstName(),
                u.getLastName(),
                u.getUserName(),
                u.getPassword(),
                u.getPosition(),
                u.getRole()
        );
    }
    public int update(Long id, Users u) {
        String sql = """
        UPDATE users
        SET first_name = ?,
            last_name = ?,
            username = ?,
            password = ?,
            position = ?,
            role = ?
        WHERE user_id = ?
    """;

        return jdbc.update(
                sql,
                u.getFirstName(),
                u.getLastName(),
                u.getUserName(),
                u.getPassword(),
                u.getPosition(),
                u.getRole(),
                id
        );
    }
    public int deleteById(Long id) {
        String sql = "DELETE FROM users WHERE user_id = ?";
        return jdbc.update(sql, id);
    }


}
