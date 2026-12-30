package com.example.score.service;

import com.example.score.common.BizException;
import com.example.score.config.TokenManager;
import com.example.score.dto.LoginDTO;
import com.example.score.entity.User;
import com.example.score.mapper.UserMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UserMapper userMapper;
    private final TokenManager tokenManager;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserMapper userMapper, TokenManager tokenManager) {
        this.userMapper = userMapper;
        this.tokenManager = tokenManager;
    }

    public Map<String, Object> login(LoginDTO dto) {
        User user = userMapper.selectByUsername(dto.getUsername());
        if (user == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BizException("账号或密码错误");
        }
        if (user.getStatus() == null || user.getStatus() == 0) {
            throw new BizException("账号已停用");
        }
        String token = tokenManager.createToken(user.getUserId());
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        Map<String, Object> info = new HashMap<>();
        info.put("userId", user.getUserId());
        info.put("username", user.getUsername());
        info.put("realName", user.getRealName());
        info.put("role", user.getRole());
        result.put("user", info);
        return result;
    }

    public User getInfo(Long userId) {
        User user = userMapper.selectById(userId);
        user.setPassword(null);
        return user;
    }
}