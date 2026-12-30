package com.example.score.mapper;

import com.example.score.entity.Clazz;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ClassMapper {
    List<Clazz> selectAll();

    int insert(Clazz clazz);

    int updateById(Clazz clazz);

    int deleteById(@Param("classId") Long classId);

    long countByMajor(@Param("majorId") Long majorId);
}
