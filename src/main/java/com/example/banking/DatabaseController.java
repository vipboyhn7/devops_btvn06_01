package com.example.banking;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DatabaseController {
    private final JdbcTemplate jdbcTemplate;

    public DatabaseController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/")
    public Map<String, Object> status() {
        String database = jdbcTemplate.queryForObject(
                "select current_database()", String.class);
        String user = jdbcTemplate.queryForObject(
                "select current_user", String.class);

        return Map.of(
                "status", "connected",
                "database", database,
                "user", user
        );
    }
}
