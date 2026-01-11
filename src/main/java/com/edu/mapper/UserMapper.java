package com.edu.mapper;

import com.edu.entity.Role;
import com.edu.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    // 根据用户名查询用户
    User selectByUsername(String username);

    // 根据用户ID查询角色
    List<Role> selectRolesByUserId(Long userId);

    // 查询所有用户（管理员用）
    List<User> selectAll();

    // 更新用户状态
    void updateStatus(User user);

    // 新增用户
    void insert(User user);

    // 给用户分配角色
    void insertUserRole(Long userId, Long roleId);
}