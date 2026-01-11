package com.edu.service;

import com.edu.entity.Classroom;
import com.edu.entity.User;
import java.util.List;

public interface AdminService {
    // 获取所有用户
    List<User> getAllUsers();

    // 更新用户状态（启用/禁用）
    void updateUserStatus(Long userId, Integer status);

    // 新增教室
    void addClassroom(Classroom classroom);

    // 删除教室
    void updateClassroom(Long classroomId, Integer status);

    // 获取所有教室
    List<Classroom> getAllClassrooms();
    // 通过ID删除教室（物理删除）
    void deleteClassroomById(Long id); // 核心删除方法
}