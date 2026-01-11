package com.edu.mapper;

import com.edu.entity.Classroom;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface ClassroomMapper{

    // 查询所有教室（无过滤条件，包含所有状态）
    List<Classroom> selectAllClassrooms();
    // 查询所有可用教室
    List<Classroom> selectAvailable();

    // 新增教室
    int insert(Classroom classroom);

    // 更新教室状态
    int updateStatus(Classroom classroom);

    void deleteClassroomById(Long classroomId); // 核心删除方法


}
