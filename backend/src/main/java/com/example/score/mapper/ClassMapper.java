package com.example.score.mapper;

import com.example.score.entity.Clazz;

import java.util.List;

public interface ClassMapper {
    List<Clazz> selectAll();

    int insert(Clazz clazz);

    int updateById(Clazz clazz);
}