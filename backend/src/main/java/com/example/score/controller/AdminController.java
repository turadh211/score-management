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

    @PostMapping("/teachers")
    public Result<Void> addTeacher(@RequestBody User user) {
        userService.addTeacher(user);
        return Result.success(null);
    }

    @PutMapping("/teachers/{id}")
    public Result<Void> updateTeacher(@PathVariable Long id, @RequestBody User user) {
        user.setUserId(id);
        userService.updateTeacher(user);
        return Result.success(null);
    }

    @DeleteMapping("/teachers/{id}")
    public Result<Void> deleteTeacher(@PathVariable Long id) {
        userService.deleteTeacher(id);
        return Result.success(null);
    }

    @GetMapping("/majors")
    public Result<List<Major>> majors() {
        return Result.success(majorService.list());
    }

    @PostMapping("/majors")
    public Result<Void> addMajor(@RequestBody Major major) {
        majorService.add(major);
        return Result.success(null);
    }

    @PutMapping("/majors/{id}")
    public Result<Void> updateMajor(@PathVariable Long id, @RequestBody Major major) {
        major.setMajorId(id);
        majorService.update(major);
        return Result.success(null);
    }

    @DeleteMapping("/majors/{id}")
    public Result<Void> deleteMajor(@PathVariable Long id) {
        majorService.delete(id);
        return Result.success(null);
    }

    @GetMapping("/classes")
    public Result<List<Clazz>> classes() {
        return Result.success(classService.list());
    }

    @PostMapping("/classes")
    public Result<Void> addClass(@RequestBody Clazz clazz) {
        classService.add(clazz);
        return Result.success(null);
    }

    @PutMapping("/classes/{id}")
    public Result<Void> updateClass(@PathVariable Long id, @RequestBody Clazz clazz) {
        clazz.setClassId(id);
        classService.update(clazz);
        return Result.success(null);
    }

    @DeleteMapping("/classes/{id}")
    public Result<Void> deleteClass(@PathVariable Long id) {
        classService.delete(id);
        return Result.success(null);
    }

    @GetMapping("/courses")
    public Result<List<Course>> courses() {
        return Result.success(courseService.listAll());
    }

    @PostMapping("/courses")
    public Result<Void> addCourse(@RequestBody Course course) {
        courseService.add(course);
        return Result.success(null);
    }

    @PutMapping("/courses/{id}")
    public Result<Void> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        course.setCourseId(id);
        courseService.update(course);
        return Result.success(null);
    }

    @DeleteMapping("/courses/{id}")
    public Result<Void> deleteCourse(@PathVariable Long id) {
        courseService.delete(id);
        return Result.success(null);
    }
}