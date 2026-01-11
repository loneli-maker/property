package com.edu.entity;

import lombok.Data;

@Data
public class StatsDTO {
    private Integer pendingCount;    // 待审批数量
    private Integer todayApproved;   // 今日审批数量
}