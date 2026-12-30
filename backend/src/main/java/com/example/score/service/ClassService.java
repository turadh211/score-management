package com.example.score.service;

import com.example.score.common.BizException;
import com.example.score.entity.Clazz;
import com.example.score.mapper.ClassMapper;
import com.example.score.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassService {

    private final ClassMapper classMapper;
    private final UserMapper userMapper;

    public ClassService(ClassMapper classMapper, UserMapper userMapper) {
        this.classMapper = classMapper;
        this.userMapper = userMapper;
    }

    public List<Clazz> list() {
        return classMapper.selectAll();
    }

    public void add(Clazz clazz) {
        classMapper.insert(clazz);
    }

    public void update(Clazz clazz) {
        classMapper.updateById(clazz);
    }

    public void delete(Long classId) {
        if (userMapper.countByClass(classId) > 0) {
            throw new BizException("该班级下还有学生，请先转移或删除学生");
        }
        classMapper.deleteById(classId);
    }
}
