package com.edu.entity.vo;

import lombok.Data;

@Data
public class ApproveVO {
    private Long applyId; // 申请ID
    private Integer status; // 审批状态：1=通过，2=驳回
    private Long approverId; // 审批人ID
    private String approveRemark; // 审批备注
}