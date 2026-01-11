package com.edu.mapper;

import com.edu.entity.BorrowApply;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TeacherApplyMapper {
    // 提交申请
    int submitApply(BorrowApply apply);

    // 查看自己的申请
    List<BorrowApply> getTeacherApplyList(@Param("teacherId") Long teacherId);

    // 查看待审批申请
    List<BorrowApply> getApprovalList();

    // 审批申请
    int approveApply(Map<String, Object> params);

    // 查看申请详情
    BorrowApply getApplyById(@Param("id") Long id);
}