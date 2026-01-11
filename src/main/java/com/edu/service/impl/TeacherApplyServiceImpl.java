package com.edu.service.impl;

import com.edu.entity.BorrowApply;
import com.edu.entity.vo.ApproveVO;
import com.edu.mapper.TeacherApplyMapper;
import com.edu.service.TeacherApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TeacherApplyServiceImpl implements TeacherApplyService {

    @Autowired
    private TeacherApplyMapper teacherApplyMapper;

    @Override
    @Transactional
    public boolean submitApply(BorrowApply apply) {
        return teacherApplyMapper.submitApply(apply) > 0;
    }

    @Override
    public List<BorrowApply> getMyApply(Long teacherId) {
        return teacherApplyMapper.getTeacherApplyList(teacherId);
    }

    @Override
    public List<BorrowApply> getApprovalList() {
        return teacherApplyMapper.getApprovalList();
    }

    @Override
    @Transactional
    public boolean approveApply(ApproveVO approveVO) {
        Map<String, Object> params = new HashMap<>();
        params.put("applyId", approveVO.getApplyId());
        params.put("status", approveVO.getStatus()); // 1=通过，2=驳回
        params.put("approverId", approveVO.getApproverId());
        params.put("approveRemark", approveVO.getApproveRemark());
        return teacherApplyMapper.approveApply(params) > 0;
    }

    @Override
    public BorrowApply getApplyDetail(Long id) {
        return teacherApplyMapper.getApplyById(id);
    }
}