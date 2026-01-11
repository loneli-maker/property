package com.edu.service;

import com.edu.entity.BorrowApply;
import java.util.List;

/**
 * 借用申请服务接口
 */
public interface BorrowService {
    /**
     * 创建借用申请
     */
    void createApply(BorrowApply apply);

    /**
     * 查询用户的申请记录
     */
    List<BorrowApply> getMyRecords(Long userId);
}
