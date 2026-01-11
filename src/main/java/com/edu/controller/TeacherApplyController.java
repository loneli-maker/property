package com.edu.controller;

import com.alibaba.fastjson.JSONObject;
import com.edu.entity.BorrowApply;
import com.edu.entity.vo.ApproveVO;
import com.edu.service.BorrowService;
import com.edu.service.TeacherApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/teacher")
@PreAuthorize("hasRole('TEACHER') or hasRole('ADMIN')")
public class TeacherApplyController {
    @Autowired
    private BorrowService borrowService;
    @Autowired
    private TeacherApplyService teacherApplyService;

    // 1. 教师提交借用申请
    @PostMapping("/apply/submit")
    public JSONObject submitApply(@RequestBody BorrowApply apply, HttpSession session) {
        JSONObject result = new JSONObject();
        try {
            Long teacherId = (Long) session.getAttribute("userId");
            apply.setUserId(teacherId);
            boolean success = teacherApplyService.submitApply(apply);
            if (success) {
                result.put("code", 200);
                result.put("msg", "申请提交成功，等待审批");
            } else {
                result.put("code", 500);
                result.put("msg", "申请提交失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "提交失败：" + e.getMessage());
        }
        return result;
    }

    // 2. 查看教师本人提交的申请
//    @GetMapping("/apply/my")
//    public JSONObject getMyApply(HttpSession session) {
//        JSONObject result = new JSONObject();
//        try {
//            Long teacherId = (Long) session.getAttribute("userId");
//            List<BorrowApply> list = teacherApplyService.getMyApply(teacherId);
//            result.put("code", 200);
//            result.put("data", list);
//        } catch (Exception e) {
//            result.put("code", 500);
//            result.put("msg", "查询失败：" + e.getMessage());
//        }
//        return result;
//    }

    // 查看教师本人提交的申请
    @GetMapping("/apply/my")
//    @PreAuthorize("hasRole('STUDENT')") // hasRole自动加ROLE_前缀，无需写ROLE_STUDENT
    public JSONObject getMyTeacherRecords(HttpSession session) { // 新增HttpSession参数，对齐apply接口
        JSONObject result = new JSONObject();
        try {
            // 1. 从Security Context获取登录用户信息（和apply接口完全一致）
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            // 排除匿名用户
            if (auth == null || "anonymousUser".equals(auth.getName())) {
                result.put("code", 401);
                result.put("msg", "请先登录");
                return result;
            }
            // 2. 获取用户名（和apply接口逻辑一致）
            String username = auth.getName();
            Long userId = null;
            // 方式1：临时从Session获取（若登录时存入了userId，和apply接口注释一致）
            userId = (Long) session.getAttribute("userId");
            // 方式2：临时兼容（未实现自定义UserDetails时，和apply接口一样用硬编码+注释提示）
            // 临时兼容：若未实现自定义UserDetails，可先从数据库根据username查userId
            // Long userId = userService.getUserIdByUsername(username);
            // 开发期间临时值（和apply接口完全一致，后续替换为真实用户ID）
//            userId = 1L;
            // 3. 若仍未获取到用户ID，返回错误（新增兜底，和apply接口参数校验逻辑对齐）
            if (userId == null) {
                result.put("code", 400);
                result.put("msg", "用户ID不存在");
                return result;
            }
            // 4. 查询当前用户的申请记录
            List<BorrowApply> records = borrowService.getMyRecords(userId);
            result.put("code", 200);
            result.put("data", records);
        } catch (Exception e) {
            // 打印异常日志（和apply接口一致）
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 3. 查看待审批申请
    @GetMapping("/apply/approval")
    @PreAuthorize("hasRole('TEACHER') or hasRole('ADMIN')")
    public JSONObject getApprovalList() {
        JSONObject result = new JSONObject();
        try {
            List<BorrowApply> list = teacherApplyService.getApprovalList();
            result.put("code", 200);
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 4. 教师审批申请
    @PostMapping("/apply/approve")
    public JSONObject approveApply(@RequestBody ApproveVO approveVO, HttpSession session) {
        JSONObject result = new JSONObject();
        try {
            Long approverId = (Long) session.getAttribute("userId");
            approveVO.setApproverId(approverId);
            boolean success = teacherApplyService.approveApply(approveVO);
            if (success) {
                result.put("code", 200);
                result.put("msg", approveVO.getStatus() == 1 ? "审批通过" : "审批驳回");
            } else {
                result.put("code", 500);
                result.put("msg", "审批操作失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "审批失败：" + e.getMessage());
        }
        return result;
    }

    // 5. 查看申请详情
    @GetMapping("/apply/detail/{id}")
    public JSONObject getApplyDetail(@PathVariable Long id) {
        JSONObject result = new JSONObject();
        try {
            BorrowApply apply = teacherApplyService.getApplyDetail(id);
            result.put("code", 200);
            result.put("data", apply);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "查询详情失败：" + e.getMessage());
        }
        return result;
    }
}