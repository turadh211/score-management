package com.example.score.service;

import com.example.score.entity.Clazz;
import com.example.score.mapper.ClassMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassService {

    private final ClassMapper classMapper;

    public ClassService(ClassMapper classMapper) {
        this.classMapper = classMapper;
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
}