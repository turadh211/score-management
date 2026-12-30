package com.example.score.mapper;

import com.example.score.entity.Major;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MajorMapper {
    List<Major> selectAll();

    int insert(Major major);

    int updateById(Major major);

    int deleteById(@Param("majorId") Long majorId);
}
