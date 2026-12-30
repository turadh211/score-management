package com.example.score.mapper;

import com.example.score.entity.Major;

import java.util.List;

public interface MajorMapper {
    List<Major> selectAll();

    int insert(Major major);

    int updateById(Major major);
}