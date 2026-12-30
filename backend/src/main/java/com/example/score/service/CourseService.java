package com.example.score.service;

import com.example.score.common.BizException;
import com.example.score.entity.Course;
import com.example.score.entity.User;
import com.example.score.mapper.CourseMapper;
import com.example.score.mapper.ScoreMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseMapper courseMapper;
    private final ScoreMapper scoreMapper;

    public CourseService(CourseMapper courseMapper, ScoreMapper scoreMapper) {
        this.courseMapper = courseMapper;
        this.scoreMapper = scoreMapper;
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

    public void delete(Long courseId) {
        if (!scoreMapper.selectByCourse(courseId).isEmpty()) {
            throw new BizException("该课程下已有成绩记录，请先删除成绩");
        }
        courseMapper.deleteById(courseId);
    }
}
