package com.example.score.controller;

import com.example.score.common.PageResult;
import com.example.score.common.Result;
import com.example.score.entity.*;
import com.example.score.service.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;
    private final MajorService majorService;
    private final ClassService classService;
    private final CourseService courseService;

    public AdminController(UserService userService, MajorService majorService,
                           ClassService classService, CourseService courseService) {
        this.userService = userService;
        this.majorService = majorService;
        this.classService = classService;
        this.courseService = courseService;
    }

    @GetMapping("/students")
    public Result<PageResult<User>> students(@RequestParam(defaultValue = "1") int page,
                                             @RequestParam(defaultValue = "10") int size,
                                             @RequestParam(required = false) String realName) {
        return Result.success(userService.pageStudents(page, size, realName));
    }

    @PostMapping("/students")
    public Result<Void> addStudent(@RequestBody User user) {
        userService.addStudent(user);
        return Result.success(null);
    }

    @PutMapping("/students/{id}")
    public Result<Void> updateStudent(@PathVariable Long id, @RequestBody User user) {
        user.setUserId(id);
        userService.updateStudent(user);
        return Result.success(null);
    }

    @DeleteMapping("/students/{id}")
    public Result<Void> deleteStudent(@PathVariable Long id) {
        userService.deleteStudent(id);
        return Result.success(null);
    }

    @GetMapping("/teachers")
    public Result<List<User>> teachers() {
        return Result.success(userService.listTeachers());
    }

    @GetMapping("/majors")
    public Result<List<Major>> majors() {
        return Result.success(majorService.list());
    }

    @GetMapping("/classes")
    public Result<List<Clazz>> classes() {
        return Result.success(classService.list());
    }

    @GetMapping("/courses")
    public Result<List<Course>> courses() {
        return Result.success(courseService.listAll());
    }
}