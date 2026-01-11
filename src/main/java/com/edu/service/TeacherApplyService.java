package com.edu.service;

import com.edu.entity.BorrowApply;
import com.edu.entity.vo.ApproveVO;

import java.util.List;

public interface TeacherApplyService {
    // 提交借用申请
    boolean submitApply(BorrowApply apply);

    // 查看教师本人申请
    List<BorrowApply> getMyApply(Long teacherId);

    // 查看待审批申请
    List<BorrowApply> getApprovalList();

    // 审批申请
    boolean approveApply(ApproveVO approveVO);

    // 查看申请详情
    BorrowApply getApplyDetail(Long id);
}