package com.edu.service.impl;

import com.edu.entity.Classroom;
import com.edu.mapper.ClassroomMapper;
import com.edu.service.ClassroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassroomServiceImpl implements ClassroomService {

    @Autowired
    private ClassroomMapper classroomMapper;

    @Override
    public List<Classroom> getAvailableClassrooms() {
        return classroomMapper.selectAvailable();
    }

    @Override
    public void addClassroom(Classroom classroom) {
        classroom.setStatus(1); // 默认可用状态
        classroomMapper.insert(classroom);
    }

    @Override
    public void updateClassroomStatus(Long id, Integer status) {
        Classroom classroom = new Classroom();
        classroom.setId(id);
        classroom.setStatus(status);
        classroomMapper.updateStatus(classroom);
    }
}
