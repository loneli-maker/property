package com.edu.service.impl;

import com.edu.entity.BorrowApply;
import com.edu.entity.StatsDTO;
import com.edu.mapper.BorrowApplyMapper;
import com.edu.service.EduService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EduServiceImpl implements EduService {

    @Autowired
    private BorrowApplyMapper borrowApplyMapper;

    @Override
    public List<BorrowApply> getPendingList() {
        return borrowApplyMapper.selectPendingList();
    }

    @Override
    public void approveApply(BorrowApply apply) {
        // 核心修改：用 LocalDateTime.now() 替代 new Date()，匹配实体类的 LocalDateTime 类型
        apply.setApproveTime(LocalDateTime.now());
        borrowApplyMapper.updateApprovalStatus(apply);
    }

    @Override
    public List<BorrowApply> getAllRecords() {
        return borrowApplyMapper.selectAllRecords();
    }

//    @Override
//    public StatsDTO getStats() {
//        StatsDTO stats = new StatsDTO();
//        // 查询待审批数量
//        List<BorrowApply> pendingList = borrowApplyMapper.selectPendingList();
//        stats.setPendingCount(pendingList.size());
//
//        // TODO: 实现今日审批数量统计逻辑
//        stats.setTodayApproved(0);
//        return stats;
//    }

    @Override
    public StatsDTO getStats(Map<String, Object> param) {
        // 兜底：无日期时查今日
        if (param == null || param.get("queryDate") == null) {
            param = new HashMap<>();
            param.put("queryDate", LocalDate.now().toString());
        }
        // 直接调用Mapper的selectStats，SQL会自动统计pendingCount和todayApproved
        return borrowApplyMapper.selectStats(param);
    }

    // 无参数版：默认查今日（可选，供不需要传参的场景调用）
    public StatsDTO getStats() {
        Map<String, Object> param = new HashMap<>();
        param.put("queryDate", LocalDate.now().toString());
        return borrowApplyMapper.selectStats(param);
    }

}