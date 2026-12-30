package com.example.score.mapper;

import com.example.score.entity.Score;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface ScoreMapper {
    List<Score> selectByStudent(@Param("studentId") Long studentId);

    List<Score> selectByCourse(@Param("courseId") Long courseId);

    Score selectByStudentCourse(@Param("studentId") Long studentId,
                                @Param("courseId") Long courseId);

    int insert(Score score);

    int updateById(Score score);

    Map<String, Object> selectCourseStats(@Param("courseId") Long courseId);
}