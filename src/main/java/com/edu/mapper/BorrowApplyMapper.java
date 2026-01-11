package com.edu.mapper;

import com.edu.entity.BorrowApply;
import com.edu.entity.StatsDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface BorrowApplyMapper {
    // 统计接口：参数为Map（接收queryDate）
    StatsDTO selectStats(Map<String, Object> param);
    /**
     * 新增申请
     */
    void insert(BorrowApply apply);
    /**
     * 根据用户ID查询申请记录
     */
    List<BorrowApply> selectByUserId(Long userId);
    /**
     查询待审批列表
     */
    List<BorrowApply> selectPendingList();
    /**
     查询所有申请记录
     */
    List<BorrowApply> selectAllRecords();
    /**
     更新审批状态
     */
    void updateApprovalStatus (BorrowApply apply);

    // 审批申请（更新状态、审批人、审批时间、备注）
//    void updateApproveStatus(@Param("id") Long id,
//                             @Param("status") Integer status,
//                             @Param("approverId") Long approverId,
//                             @Param("approveRemark") String approveRemark);
}
