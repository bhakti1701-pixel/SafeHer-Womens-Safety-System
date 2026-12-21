
package com.safeher.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    private final JdbcTemplate jdbcTemplate;

    public HealthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "success",
            "message", "SafeHer backend is running"
        );
    }

    @GetMapping("/api/health/db")
    public Map<String, String> databaseHealth() {

        Integer result = jdbcTemplate.queryForObject(
            "SELECT 1",
            Integer.class
        );

        return Map.of(
            "status", "success",
            "database", result == 1 ? "Connected" : "Failed"
        );
    }
}
