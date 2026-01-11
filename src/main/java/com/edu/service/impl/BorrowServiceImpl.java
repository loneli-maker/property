package com.edu.service.impl;

import com.edu.entity.BorrowApply;
import com.edu.mapper.BorrowApplyMapper;
import com.edu.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 借用申请服务实现
 */
@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowApplyMapper borrowApplyMapper;

    @Override
    public void createApply(BorrowApply apply) {
        // 保存申请记录
        borrowApplyMapper.insert(apply);
    }

    @Override
    public List<BorrowApply> getMyRecords(Long userId) {
        // 查询用户的申请记录
        return borrowApplyMapper.selectByUserId(userId);
    }
}
