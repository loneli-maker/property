package com.edu.entity;

import lombok.Data;

@Data
public class RolePermission {
    private Long id;                 // 关联ID
    private Long roleId;             // 角色ID（关联sys_role.id）
    private Long permId;             // 权限ID（关联sys_permission.id）
}