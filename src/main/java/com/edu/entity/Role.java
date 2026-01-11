package com.edu.entity;

import lombok.Data;

import java.util.List;

@Data
public class Role {
    private Long id;                 // 角色ID
    private String roleCode;         // 角色编码（如"ROLE_STUDENT"）
    private String roleName;         // 角色名称（如"学生"）
    private String roleDesc;         // 角色描述（如"可申请借用教室"）

    // 新增权限列表
    private List<Permission> permissionList;

    // Getter + Setter
    public List<Permission> getPermissionList() {
        return permissionList;
    }
    public void setPermissionList(List<Permission> permissionList) {
        this.permissionList = permissionList;
    }
}