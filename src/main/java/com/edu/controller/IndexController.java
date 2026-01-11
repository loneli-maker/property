package com.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
//@RestController("/user")
public class IndexController {

    @RequestMapping(value = {"/login"},method = RequestMethod.GET)
    public String login() {
        return "login";
    }

    @RequestMapping({"/", "/index"})
    public String toIndex() {
        return "index";
    }

    @RequestMapping({"/test"})
    public String toTest() {
        return "test";
    }

    @RequestMapping({ "/student/classrooms"})
    public String toClassrooms() {
        return "student/classrooms";
    }

    @RequestMapping({"/student/my-records"})
    public String toMy_records() {
        return "student/my-records";
    }
    @GetMapping("/admin/userManager")
    public String toUserManage() {
        return "admin/user-manager"; //
    }

        @GetMapping("/admin/classroomManager")
        public String toClassroomsManager() {
            return "admin/classroom-manager";

    }
    @GetMapping("/admin/borrowRecord")
        public String toborrowRecord() {
            return "admin/classrooms-manager";

    }
    @GetMapping("/loginout")
    public String tologinout() {
        return "login";

    }
    @GetMapping("/edu/classroom-approve")
    public String toclassroom_approve() {
        return "edu/classroom-approve";
    }

    @GetMapping("/edu/edu-stats")
    public String toStatsPage() {
        return "edu/edu-stats";
    }

    @GetMapping("/edu/edu-pending")
    public String toPendingPage() {
        return "edu/edu-pending";
    }

    @GetMapping("/edu/edu-all-records")
    public String toAllRecordsPage() {
        return "edu/edu-all-records";
    }

    @GetMapping("/teacher/apply-approval")
    public String toapproval() {
        return "teacher/apply-approval";
    }

    @GetMapping("/teacher/apply-my")
    public String toapply_my() {
        return "teacher/apply-my";
    }

    @GetMapping("/teacher/apply-submit")
    public String toapply_submit() {
        return "teacher/apply-submit";
    }




}
