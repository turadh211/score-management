package com.example.score.service;

import com.example.score.entity.Course;
import com.example.score.entity.User;
import com.example.score.mapper.CourseMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseMapper courseMapper;

    public CourseService(CourseMapper courseMapper) {
        this.courseMapper = courseMapper;
    }

    public List<Course> listAll() {
        return courseMapper.selectAll();
    }

    public List<Course> listByTeacher(Long teacherId) {
        return courseMapper.selectByTeacher(teacherId);
    }

    public Course getById(Long courseId) {
        return courseMapper.selectById(courseId);
    }

    public List<User> listStudents(Long courseId) {
        return courseMapper.selectStudentsByCourse(courseId);
    }

    public void add(Course course) {
        courseMapper.insert(course);
    }

    public void update(Course course) {
        courseMapper.updateById(course);
    }
}