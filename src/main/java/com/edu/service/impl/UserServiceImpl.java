package com.edu.service.impl;

import com.edu.entity.Role;
import com.edu.entity.User;
import com.edu.mapper.UserMapper;
import com.edu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User getByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userMapper.selectAll();
        // 补充角色名称
        users.forEach(user -> {
            List<Role> roles = userMapper.selectRolesByUserId(user.getId());
            user.setRoleNames(roles.stream()
                    .map(Role::getRoleName)
                    .collect(Collectors.joining(",")));
        });
        return users;
    }

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. 查询用户
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        // 2. 查询用户角色（数据库中role_code是ROLE_STUDENT）
        List<Role> roles = userMapper.selectRolesByUserId(user.getId());
        if (roles.isEmpty()) {
            throw new UsernameNotFoundException("用户无角色权限");
        }

        // 3. 提取角色权限（直接用数据库的role_code，比如ROLE_STUDENT）
        List<String> roleCodes = roles.stream()
                .map(Role::getRoleCode)
                .collect(Collectors.toList());

        // 4. 构建UserDetails（权限直接用roleCodes，无需加前缀）
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword()) // 明文密码（开发环境）
                .authorities(roleCodes.toArray(new String[0])) // 权限列表：[ROLE_STUDENT]
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(user.getStatus() != 1) // 状态非1则禁用
                .build();
    }
}