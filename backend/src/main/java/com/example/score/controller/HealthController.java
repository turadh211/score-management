package com.example.score.controller;

import com.example.score.common.Result;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    private final JdbcTemplate jdbcTemplate;

    public HealthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Integer one = jdbcTemplate.queryForObject("select 1", Integer.class);
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("app", "ok");
        data.put("db", one != null && one == 1 ? "ok" : "down");
        return Result.success(data);
    }
}
