package com.edu.service;

import com.edu.entity.Classroom;
import java.util.List;

public interface ClassroomService {
    // 获取所有可用教室
    List<Classroom> getAvailableClassrooms();

    // 添加教室（管理员）
    void addClassroom(Classroom classroom);

    // 更新教室状态（管理员）
    void updateClassroomStatus(Long id, Integer status);
}
