package com.example.score.service;

import com.example.score.mapper.ScoreMapper;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class StatsService {

    private final ScoreMapper scoreMapper;

    public StatsService(ScoreMapper scoreMapper) {
        this.scoreMapper = scoreMapper;
    }

    public Map<String, Object> courseStats(Long courseId) {
        return scoreMapper.selectCourseStats(courseId);
    }
}