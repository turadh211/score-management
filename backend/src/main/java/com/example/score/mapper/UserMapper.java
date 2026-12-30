package com.example.score.mapper;

import com.example.score.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    User selectByUsername(@Param("username") String username);

    User selectById(@Param("userId") Long userId);

    long countStudents(@Param("realName") String realName);

    List<User> selectStudentPage(@Param("realName") String realName,
                                 @Param("offset") int offset,
                                 @Param("size") int size);

    List<User> selectTeacherList();

    long countByClass(@Param("classId") Long classId);

    int insert(User user);

    int updateById(User user);

    int deleteById(@Param("userId") Long userId);
}