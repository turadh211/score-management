package com.example.score.service;

import com.example.score.common.BizException;
import com.example.score.entity.Score;
import com.example.score.mapper.ScoreMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class ScoreService {

    private static final BigDecimal USUAL_RATIO = new BigDecimal("0.3");
    private static final BigDecimal EXAM_RATIO = new BigDecimal("0.7");

    private final ScoreMapper scoreMapper;

    public ScoreService(ScoreMapper scoreMapper) {
        this.scoreMapper = scoreMapper;
    }

    public List<Score> listByStudent(Long studentId) {
        return scoreMapper.selectByStudent(studentId);
    }

    public List<Score> listByCourse(Long courseId) {
        return scoreMapper.selectByCourse(courseId);
    }

    public void save(Score score) {
        if (score.getUsualScore() == null || score.getExamScore() == null) {
            throw new BizException("平时成绩和期末成绩不能为空");
        }
        BigDecimal raw = score.getUsualScore().multiply(USUAL_RATIO)
                .add(score.getExamScore().multiply(EXAM_RATIO));
        score.setGrade(gradeOf(raw.doubleValue()));
        score.setTotalScore(raw.setScale(1, RoundingMode.HALF_UP));
        Score old = scoreMapper.selectByStudentCourse(score.getStudentId(), score.getCourseId());
        if (old == null) {
            scoreMapper.insert(score);
        } else {
            score.setScoreId(old.getScoreId());
            scoreMapper.updateById(score);
        }
    }

    public void update(Long scoreId, Score score) {
        score.setScoreId(scoreId);
        if (score.getUsualScore() == null || score.getExamScore() == null) {
            throw new BizException("平时成绩和期末成绩不能为空");
        }
        BigDecimal raw = score.getUsualScore().multiply(USUAL_RATIO)
                .add(score.getExamScore().multiply(EXAM_RATIO));
        score.setGrade(gradeOf(raw.doubleValue()));
        score.setTotalScore(raw.setScale(1, RoundingMode.HALF_UP));
        scoreMapper.updateById(score);
    }

    private String gradeOf(double raw) {
        if (raw >= 90) return "优秀";
        if (raw >= 80) return "良好";
        if (raw >= 70) return "中等";
        if (raw >= 60) return "及格";
        return "不及格";
    }
}