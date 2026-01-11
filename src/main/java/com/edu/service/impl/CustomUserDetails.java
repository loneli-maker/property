package com.edu.service.impl;

import com.edu.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 自定义UserDetails，封装完整的用户信息（解决getId()爆红问题）
 */
public class CustomUserDetails implements UserDetails {

    private final User user; // 你的用户实体（包含id、username等）
    private final List<GrantedAuthority> authorities; // 用户角色权限

    // 构造方法：传入用户实体和角色码（如"STUDENT"）
    public CustomUserDetails(User user, List<String> roleCodes) {
        this.user = user;
        // 给角色码加ROLE_前缀（适配hasRole校验）
        this.authorities = roleCodes.stream()
                .map(roleCode -> new SimpleGrantedAuthority("ROLE_" + roleCode))
                .collect(Collectors.toList());
    }

    // 新增getId()方法，解决session存userId时的爆红问题
    public Long getId() {
        return user.getId();
    }

    // 获取用户名（Security核心方法）
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    // 获取密码（Security核心方法）
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    // 获取用户角色权限（Security核心方法）
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    // 以下方法均返回true（根据业务需求调整，比如用户禁用时返回false）
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return user.getStatus() == 1; // 适配你的用户状态（1=启用）
    }

    // 可选：获取原始User实体
    public User getUser() {
        return user;
    }
}