package com.example.score.service;

import com.example.score.common.BizException;
import com.example.score.common.PageResult;
import com.example.score.entity.User;
import com.example.score.mapper.CourseMapper;
import com.example.score.mapper.UserMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final CourseMapper courseMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserMapper userMapper, CourseMapper courseMapper) {
        this.userMapper = userMapper;
        this.courseMapper = courseMapper;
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

    public void addTeacher(User user) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            throw new BizException("教师账号不能为空");
        }
        if (userMapper.selectByUsername(user.getUsername()) != null) {
            throw new BizException("账号已存在：" + user.getUsername());
        }
        user.setRole("teacher");
        user.setStatus(1);
        user.setPassword(passwordEncoder.encode(user.getPassword() == null || user.getPassword().isEmpty()
                ? "123456" : user.getPassword()));
        userMapper.insert(user);
    }

    public void updateTeacher(User user) {
        User old = userMapper.selectById(user.getUserId());
        if (old == null || !"teacher".equals(old.getRole())) {
            throw new BizException("教师不存在");
        }
        user.setRole("teacher");
        if (user.getUsername() != null && !user.getUsername().equals(old.getUsername())) {
            User same = userMapper.selectByUsername(user.getUsername());
            if (same != null && !same.getUserId().equals(user.getUserId())) {
                throw new BizException("账号已存在：" + user.getUsername());
            }
        }
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            user.setPassword(null);
        }
        userMapper.updateById(user);
    }

    public void deleteTeacher(Long userId) {
        User old = userMapper.selectById(userId);
        if (old == null || !"teacher".equals(old.getRole())) {
            throw new BizException("教师不存在");
        }
        if (!courseMapper.selectByTeacher(userId).isEmpty()) {
            throw new BizException("该教师还有授课课程，请先删除或改派课程");
        }
        userMapper.deleteById(userId);
    }
}
