package com.edu.service;

import com.edu.entity.BorrowApply;
import com.edu.entity.StatsDTO;

import java.util.List;
import java.util.Map;

public interface EduService {

    // 获取待审批列表
    List<BorrowApply> getPendingList();

    // 审批申请
    void approveApply(BorrowApply apply);

    // 获取所有借用记录
    List<BorrowApply> getAllRecords();

    /**
     * 统计审批数据（默认查询今日）
     * @return 统计结果（待审批数量、今日审批数量）
     */
    StatsDTO getStats();

    /**
     * 统计审批数据（支持指定日期查询）
     * @param param 入参Map，包含key: queryDate（查询日期，格式：yyyy-MM-dd）
     * @return 统计结果（待审批数量、指定日期审批数量）
     */
    StatsDTO getStats(Map<String, Object> param);


}
