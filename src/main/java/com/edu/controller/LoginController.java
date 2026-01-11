package com.edu.controller;

import com.alibaba.fastjson.JSONObject;
import com.edu.entity.User;
import com.edu.service.UserService;
import com.edu.service.impl.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;
@RestController
public class LoginController {
    @Autowired
    private AuthenticationManager authenticationManager; // 注入认证管理器（SecurityConfig中已暴露）

    @Autowired
    private UserService userService;

    @PostMapping("/loginServlet")
    public JSONObject login(@RequestBody Map<String, String> loginInfo, HttpServletRequest request) {
        JSONObject result = new JSONObject();
        String username = loginInfo.get("username");
        String password = loginInfo.get("password");

        // 1. 校验参数
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            result.put("code", 400);
            result.put("msg", "用户名和密码不能为空");
            return result;
        }

        try {
            // 2. 构建未认证的Token（核心：触发Security认证）
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, password);
            // 3. 调用AuthenticationManager完成认证（会自动调用UserService的loadUserByUsername）
            Authentication authenticatedAuth = authenticationManager.authenticate(authToken);

            // 4. 将认证信息写入SecurityContext（让Security感知已登录）
            SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            securityContext.setAuthentication(authenticatedAuth);
            SecurityContextHolder.setContext(securityContext);

            // 5. 强制创建Session并存储SecurityContext（关键：跨请求保留认证态）
            HttpSession session = request.getSession(true); // true=强制创建Session
            session.setAttribute("SPRING_SECURITY_CONTEXT", securityContext); // Security默认从这个Key读取认证态

            // 6. 手动存储用户信息（兼容你原有逻辑）
            User user = userService.getByUsername(username);
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("realName", user.getRealName());
            session.setAttribute("roleNames", user.getRoleNames());
            session.setAttribute("user", user);
            session.setAttribute("role_code", authenticatedAuth.getAuthorities());

            // 打印认证信息（调试用）
            System.out.println("登录成功后认证角色: " + authenticatedAuth.getAuthorities());
            System.out.println("当前用户姓名: " + user.getUsername());
            System.out.println("真实姓名" + user.getRealName());
            System.out.println("真实角色" + user.getRoleNames());

            // 7. 返回结果
            result.put("code", 200);
            result.put("msg", "登录成功！即将跳转到首页");
            result.put("redirectUrl", "/student/classrooms");
            result.put("data", user);

        } catch (BadCredentialsException e) {
            // 账号/密码错误
            result.put("code", 401);
            result.put("msg", "账号或密码错误");
        } catch (Exception e) {
            // 其他异常
            result.put("code", 500);
            result.put("msg", "登录失败：" + e.getMessage());
            e.printStackTrace(); // 调试用
        }

        return result;
    }
}