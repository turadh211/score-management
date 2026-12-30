package com.example.score.controller;

import com.example.score.common.Result;
import com.example.score.service.StatsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/course/{cid}")
    public Result<Map<String, Object>> courseStats(@PathVariable Long cid) {
        return Result.success(statsService.courseStats(cid));
    }
}