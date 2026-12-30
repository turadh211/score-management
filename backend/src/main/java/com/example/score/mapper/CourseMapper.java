package com.example.score.mapper;

import com.example.score.entity.Course;
import com.example.score.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CourseMapper {
    List<Course> selectAll();

    List<Course> selectByTeacher(@Param("teacherId") Long teacherId);

    Course selectById(@Param("courseId") Long courseId);

    List<User> selectStudentsByCourse(@Param("courseId") Long courseId);

    int insert(Course course);

    int updateById(Course course);

    int deleteById(@Param("courseId") Long courseId);
}
