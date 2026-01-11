package com.edu.controller;

import com.alibaba.fastjson.JSONObject;
import com.edu.entity.BorrowApply;
import com.edu.entity.StatsDTO;
import com.edu.service.EduService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/edu")
@PreAuthorize("hasRole('EDUCATIONAL_STAFF') or hasRole('ADMIN')")
public class EduController {

    @Autowired
    private EduService eduService;

    // 获取待审批列表
    @GetMapping("/pending")
    public JSONObject getPendingList() {
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("data", eduService.getPendingList());
        return result;
    }

    // 审批申请
    @PostMapping("/approve")
    public JSONObject approve(@RequestBody BorrowApply apply) {
        JSONObject result = new JSONObject();
        try {
            // 获取当前登录用户ID作为审批人
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            // TODO: 从认证信息中获取用户ID
            apply.setApproverId(2L); // 临时测试用
            eduService.approveApply(apply);
            result.put("code", 200);
            result.put("msg", "审批成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "审批失败：" + e.getMessage());
        }
        return result;
    }

    // 获取所有借用记录
    @GetMapping("/all-records")
    public JSONObject getAllRecords() {
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("data", eduService.getAllRecords());
        return result;
    }
    // 获取统计数据（支持传queryDate参数，兼容前端日期选择器）
    @GetMapping("/stats")
    public JSONObject getStats(@RequestParam(required = false) String queryDate) {
        JSONObject result = new JSONObject();
        try {
            Map<String, Object> param = new HashMap<>();
            // 前端传了日期就用传的，没传就查今日
            if (queryDate != null && !queryDate.trim().isEmpty()) {
                param.put("queryDate", queryDate);
            }
            // 调用带参的service方法
            StatsDTO stats = eduService.getStats(param);

            result.put("code", 200);
            result.put("msg", "查询成功");
            result.put("data", stats);
        } catch (Exception e) {
            // 异常时返回错误码和提示
            result.put("code", 500);
            result.put("msg", "统计查询失败：" + e.getMessage());
            result.put("data", null);
            // 打印异常日志（便于排查）
            e.printStackTrace();
        }
        return result;
    }

}