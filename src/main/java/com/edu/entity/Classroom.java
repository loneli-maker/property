package com.edu.entity;

import lombok.Data;

@Data
public class Classroom {
    private Long id;
    private String roomNo;      // 教室编号（如：教1-101）
    private String building;    // 所属楼宇（如：第一教学楼）
    private Integer capacity;   // 容纳人数
    private String equipment;   // 设备（投影仪/白板等）
    private Integer status;     // 状态：1-可用，0-维护中
}
