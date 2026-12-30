package com.example.score.service;

import com.example.score.common.PageResult;
import com.example.score.entity.User;
import com.example.score.mapper.UserMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public PageResult<User> pageStudents(Integer page, Integer size, String realName) {
        int p = page == null || page < 1 ? 1 : page;
        int s = size == null || size < 1 ? 10 : Math.min(size, 100);
        long total = userMapper.countStudents(realName);
        List<User> list = userMapper.selectStudentPage(realName, (p - 1) * s, s);
        list.forEach(u -> u.setPassword(null));
        return new PageResult<>(total, p, s, list);
    }

    public List<User> listTeachers() {
        List<User> list = userMapper.selectTeacherList();
        list.forEach(u -> u.setPassword(null));
        return list;
    }

    public void addStudent(User user) {
        user.setRole("student");
        user.setStatus(1);
        user.setPassword(passwordEncoder.encode(user.getPassword() == null ? "123456" : user.getPassword()));
        userMapper.insert(user);
    }

    public void updateStudent(User user) {
        user.setRole("student");
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            user.setPassword(null);
        }
        userMapper.updateById(user);
    }

    public void deleteStudent(Long userId) {
        userMapper.deleteById(userId);
    }
}