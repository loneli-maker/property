package com.edu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;

@SpringBootApplication
@MapperScan("com.edu.mapper")
//@EnableGlobalMethodSecurity(prePostEnabled = true) // 开启方法级权限控制(配置类已写）
public class ClassroomBorrowApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClassroomBorrowApplication.class, args);
    }
}
