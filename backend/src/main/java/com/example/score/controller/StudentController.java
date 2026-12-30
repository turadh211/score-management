package com.example.score.controller;

import com.example.score.common.Result;
import com.example.score.entity.Score;
import com.example.score.service.ScoreService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final ScoreService scoreService;

    public StudentController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    @GetMapping("/scores")
    public Result<List<Score>> myScores(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        return Result.success(scoreService.listByStudent(studentId));
    }
}