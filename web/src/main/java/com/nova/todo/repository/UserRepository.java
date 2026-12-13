package com.nova.todo.repository;

import com.nova.todo.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * All SQL for the "users" table is written here by hand.
 */
@Repository
public class UserRepository {

    private final JdbcTemplate jdbc;

    public UserRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Save a new user:  INSERT INTO users ...
    public void save(User user) {
        String sql = "INSERT INTO users (name, username, password) VALUES (?, ?, ?)";
        jdbc.update(sql, user.getName(), user.getUsername(), user.getPassword());
    }

    // Find one user by username. Returns null if there is no such user.
    public User findByUsername(String username) {
        String sql = "SELECT id, name, username, password FROM users WHERE username = ?";
        List<User> users = jdbc.query(sql, (rs, rowNum) -> new User(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("username"),
                rs.getString("password")
        ), username);

        if (users.isEmpty()) {
            return null;
        }
        return users.get(0);
    }
}
