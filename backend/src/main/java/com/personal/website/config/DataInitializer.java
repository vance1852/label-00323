package com.personal.website.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.personal.website.entity.User;
import com.personal.website.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // 检查并更新 admin 用户的密码
        User admin = userMapper.selectOne(
            new LambdaQueryWrapper<User>().eq(User::getUsername, "admin")
        );
        
        if (admin != null) {
            String encodedPassword = passwordEncoder.encode("admin123");
            admin.setPassword(encodedPassword);
            userMapper.updateById(admin);
            log.info("Admin password has been reset to 'admin123'");
        }
    }
}
