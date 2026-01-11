package com.edu.entity;

import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class User {
    private Long id;                 // 用户ID
    private String username;         // 登录用户名（唯一）
    private String password;         // 密码（加密存储）
    private String realName;         // 真实姓名（如"张三"）
    private Integer status;          // 状态：1-启用，0-禁用
    private Date createTime;         // 创建时间

    // 扩展字段（非数据库字段，用于前端展示）
    private String roleNames;        // 角色名称集合（如"学生,管理员"）

    // 新增角色列表（替换原来的 roles）
    private List<Role> roleList;

    // Getter + Setter
    public List<Role> getRoleList() {
        return roleList;
    }
    public void setRoleList(List<Role> roleList) {
        this.roleList = roleList;
    }
}