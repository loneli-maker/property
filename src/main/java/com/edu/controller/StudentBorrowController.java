package com.edu.controller;

import com.alibaba.fastjson.JSONObject;
import com.edu.entity.BorrowApply;
import com.edu.entity.Classroom;
import com.edu.service.BorrowService;
import com.edu.service.ClassroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/student/borrow")
//@CrossOrigin(origins = "http://localhost:63342")
@CrossOrigin(origins = "http://localhost:63342", allowCredentials = "true")
@PreAuthorize("hasRole('STUDENT') or hasRole('ADMIN')")
public class StudentBorrowController {

    @Autowired
    private ClassroomService classroomService;

    @Autowired
    private BorrowService borrowService;


    // 获取可用教室列表
    @GetMapping("/classrooms")
//    @PreAuthorize("hasRole('ROLE_STUDENT')")
//    @PreAuthorize("hasRole('STUDENT')") // 注意：hasRole会自动加ROLE_前缀，所以写STUDENT即可（不要写ROLE_STUDENT）
    public JSONObject getAvailableClassrooms() {
        // 打印当前用户认证信息
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("当前用户是否登录：" + auth.isAuthenticated()); // 登录后应为 true（除 anonymousUser 外）
        System.out.println("当前用户名：" + auth.getName()); // 登录后应为具体用户名，而非 anonymousUser
        System.out.println("当前用户角色列表：" + auth.getAuthorities()); // 需包含 ROLE_STUDENT
        JSONObject result = new JSONObject();
        List<Classroom> classrooms = classroomService.getAvailableClassrooms();
        result.put("code", 200);
        result.put("data", classrooms);
        return result;
    }

    // 提交借用申请（优化版）
    @PostMapping("/apply")
    public JSONObject submitApply(@RequestBody BorrowApply apply, HttpSession session) {
        JSONObject result = new JSONObject();
        // 1. 校验必填参数
        if (apply.getRoomNo() == null || apply.getRoomNo().trim().isEmpty()) {
            result.put("code", 400);
            result.put("msg", "教室编号不能为空");
            return result;
        }
        if (apply.getStartTime() == null || apply.getEndTime() == null) {
            result.put("code", 400);
            result.put("msg", "借用时间不能为空");
            return result;
        }
        if (apply.getReason() == null || apply.getReason().trim().isEmpty()) {
            result.put("code", 400);
            result.put("msg", "借用用途不能为空");
            return result;
        }
        // 原参数校验逻辑后新增
        if (apply.getClassroomId() == null) {
            result.put("code", 400);
            result.put("msg", "教室ID不能为空");
            return result;
        }
        if (apply.getStartTime().isAfter(apply.getEndTime())) {
            result.put("code", 400);
            result.put("msg", "开始时间不能晚于结束时间");
            return result;
        }

        try {
            // 2. 从Security Context获取登录用户信息（推荐）
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            // 排除匿名用户
            if (auth == null || "anonymousUser".equals(auth.getName())) {
                result.put("code", 401);
                result.put("msg", "请先登录");
                return result;
            }
            // 获取用户名（若需用户ID，需从UserDetails/数据库查询）
//            String username = auth.getName();
            // 方式1：若UserDetails包含用户ID（推荐）
//            Long userId = null;
//            if (auth.getPrincipal() instanceof UserDetails) {
                // 需自定义UserDetails，存储userId（示例：MyUserDetails实现UserDetails）
                // MyUserDetails userDetails = (MyUserDetails) auth.getPrincipal();
                // userId = userDetails.getUserId();
//            }
//             方式2：临时从Session获取（若登录时存入了userId）
             Long userId = (Long) session.getAttribute("userId");
            System.out.println("当前用户ID: " + userId);
            // 临时兼容：若未实现自定义UserDetails，可先从数据库根据username查userId
            // Long userId = userService.getUserIdByUsername(username);

            // 开发期间临时值（后续替换为真实用户ID）
//            userId = 1L;

            // 3. 设置申请基础信息
            apply.setUserId(userId); // 登录用户ID
            apply.setStatus(0); // 0-待审批

            // 4. 调用服务层提交
            borrowService.createApply(apply);

            result.put("code", 200);
            result.put("msg", "申请提交成功，等待审批");
        } catch (Exception e) {
            // 打印异常日志（便于排查）
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "申请失败：" + e.getMessage());
        }
        return result;
    }

    // 提交借用申请
//    @PostMapping("/apply")
//    @PreAuthorize("hasRole('ROLE_STUDENT')")
//    public JSONObject submitApply(@RequestBody BorrowApply apply) {
//        JSONObject result = new JSONObject();
//        try {
//            // 实际项目中应从登录信息中获取当前用户ID
//            apply.setUserId(1L); // 测试用学生ID
//            apply.setStatus(0); // 0-待审批
//            borrowService.createApply(apply);
//            result.put("code", 200);
//            result.put("msg", "申请提交成功，等待审批");
//        } catch (Exception e) {
//            result.put("code", 500);
//            result.put("msg", "申请失败：" + e.getMessage());
//        }
//        return result;
//    }

// 查询我的申请记录
    @GetMapping("/my-records")
    @PreAuthorize("hasRole('STUDENT')") // hasRole自动加ROLE_前缀，无需写ROLE_STUDENT
    public JSONObject getMyRecords(HttpSession session) { // 新增HttpSession参数，对齐apply接口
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
}
