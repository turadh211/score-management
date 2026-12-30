package com.example.score.controller;

import com.example.score.common.Result;
import com.example.score.entity.Course;
import com.example.score.entity.Score;
import com.example.score.entity.User;
import com.example.score.service.CourseService;
import com.example.score.service.ScoreService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final CourseService courseService;
    private final ScoreService scoreService;

    public TeacherController(CourseService courseService, ScoreService scoreService) {
        this.courseService = courseService;
        this.scoreService = scoreService;
    }

    @GetMapping("/courses")
    public Result<List<Course>> courses(HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        return Result.success(courseService.listByTeacher(teacherId));
    }

    @GetMapping("/courses/{cid}/students")
    public Result<List<User>> students(@PathVariable Long cid) {
        return Result.success(courseService.listStudents(cid));
    }

    @GetMapping("/courses/{cid}/scores")
    public Result<List<Score>> scores(@PathVariable Long cid) {
        return Result.success(scoreService.listByCourse(cid));
    }

    @PostMapping("/scores")
    public Result<Void> saveScore(@RequestBody Score score) {
        scoreService.save(score);
        return Result.success(null);
    }

    @PutMapping("/scores/{id}")
    public Result<Void> updateScore(@PathVariable Long id, @RequestBody Score score) {
        scoreService.update(id, score);
        return Result.success(null);
    }
}