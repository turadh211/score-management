package com.example.score.service;

import com.example.score.common.BizException;
import com.example.score.entity.Major;
import com.example.score.mapper.ClassMapper;
import com.example.score.mapper.MajorMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MajorService {

    private final MajorMapper majorMapper;
    private final ClassMapper classMapper;

    public MajorService(MajorMapper majorMapper, ClassMapper classMapper) {
        this.majorMapper = majorMapper;
        this.classMapper = classMapper;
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

    public void delete(Long majorId) {
        if (classMapper.countByMajor(majorId) > 0) {
            throw new BizException("该专业下还有班级，请先删除或调整班级");
        }
        majorMapper.deleteById(majorId);
    }
}
