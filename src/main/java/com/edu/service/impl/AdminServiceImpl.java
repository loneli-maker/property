package com.edu.service.impl;

import com.edu.entity.Classroom;
import com.edu.entity.User;
import com.edu.mapper.ClassroomMapper;
import com.edu.mapper.UserMapper;
import com.edu.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ClassroomMapper classroomMapper;

    @Override
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    @Override
    public void updateUserStatus(Long userId, Integer status) {
        User user = new User();
        user.setId(userId);
        user.setStatus(status);
        userMapper.updateStatus(user);
    }

    @Override
    public void addClassroom(Classroom classroom) {
        classroom.setStatus(1); // 默认可用
        classroomMapper.insert(classroom);
    }

    @Override
    public void updateClassroom(Long classroomId, Integer status) {
        Classroom classroom = new Classroom();
        classroom.setId(classroomId);
        classroom.setStatus(status); // 禁用状态
        classroomMapper.updateStatus(classroom);
    }

    @Override
    public List<Classroom> getAllClassrooms() {
        // 调用Mapper层的查询方法
        List<Classroom> classrooms = classroomMapper.selectAllClassrooms();
        // Java 8 替代方案：返回空列表（Collections.emptyList()）
        return classrooms == null ? Collections.emptyList() : classrooms;
    }
    // 通过ID物理删除教室（核心实现）
    @Override
    public void deleteClassroomById(Long id) {
        classroomMapper.deleteClassroomById(id);
    }
}