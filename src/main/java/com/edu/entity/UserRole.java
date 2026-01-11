package com.edu.entity;

import lombok.Data;

@Data
public class UserRole {
    private Long id;                 // 关联ID
    private Long userId;             // 用户ID（关联sys_user.id）
    private Long roleId;             // 角色ID（关联sys_role.id）
}