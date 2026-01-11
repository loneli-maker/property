package com.edu.controller;

import com.alibaba.fastjson.JSONObject;
import com.edu.entity.Classroom;
import com.edu.entity.User;
import com.edu.mapper.ClassroomMapper;
import com.edu.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    @Autowired
    private ClassroomMapper classroomMapper;
    @Autowired
    private AdminService adminService;

    // 获取所有用户
    @GetMapping("/users")
    public JSONObject getAllUsers() {
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("data", adminService.getAllUsers());
        return result;
    }

    // 更新用户状态
    @PostMapping("/user/status")
    public JSONObject updateUserStatus(@RequestParam Long userId, @RequestParam Integer status) {
        JSONObject result = new JSONObject();
        try {
            adminService.updateUserStatus(userId, status);
            result.put("code", 200);
            result.put("msg", "状态更新成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "更新失败：" + e.getMessage());
        }
        return result;
    }

    // 新增教室
    @PostMapping("/classroom")
    public JSONObject addClassroom(@RequestBody Classroom classroom) {
        JSONObject result = new JSONObject();
        try {
            adminService.addClassroom(classroom);
            result.put("code", 200);
            result.put("msg", "教室添加成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "添加失败：" + e.getMessage());
        }
        return result;
    }
    // 获取所有教室（补充接口）
    @GetMapping("/classrooms")
    public JSONObject getAllClassrooms() {
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("data", adminService.getAllClassrooms());
        return result;
    }

    // 通过ID物理删除教室（核心接口）
    @DeleteMapping("/classroom/{id}")
    public JSONObject deleteClassroomById(@PathVariable Long id) {
        JSONObject result = new JSONObject();
        try {
            adminService.deleteClassroomById(id); // 调用删除方法
            result.put("code", 200);
            result.put("msg", "教室删除成功（物理删除）");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "删除失败：" + e.getMessage());
        }
        return result;
    }

    // 修改教室状态（启用/禁用）
    @PostMapping("/classroom/status")
    public JSONObject updateClassroomStatus(@RequestParam Long classroomId, @RequestParam Integer status) {
        JSONObject result = new JSONObject();
        try {
            adminService.updateClassroom(classroomId, status);
            result.put("code", 200);
            result.put("msg", status == 1 ? "教室启用成功" : "教室禁用成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "状态更新失败：" + e.getMessage());
        }
        return result;
    }


}