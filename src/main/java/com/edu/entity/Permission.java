package com.edu.entity;

import lombok.Data;

@Data
public class Permission {
    private Long id;                 // 权限ID
    private String permCode;         // 权限编码（如"student:borrow:apply"）
    private String permName;         // 权限名称（如"学生借用申请"）
    private String url;              // 接口路径（如"/api/student/borrow/*"）
    private String method;           // 请求方法（如"GET,POST"）
}