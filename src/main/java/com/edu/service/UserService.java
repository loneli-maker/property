package com.edu.service;

import com.edu.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import java.util.List;

public interface UserService extends UserDetailsService {
    // 根据用户名查询用户
    User getByUsername(String username);

    // 查询所有用户
    List<User> getAllUsers();
}