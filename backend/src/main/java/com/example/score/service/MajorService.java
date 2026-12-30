package com.example.score.service;

import com.example.score.entity.Major;
import com.example.score.mapper.MajorMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MajorService {

    private final MajorMapper majorMapper;

    public MajorService(MajorMapper majorMapper) {
        this.majorMapper = majorMapper;
    }

    public List<Major> list() {
        return majorMapper.selectAll();
    }

    public void add(Major major) {
        majorMapper.insert(major);
    }

    public void update(Major major) {
        majorMapper.updateById(major);
    }
}