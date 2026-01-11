package com.edu.config;

import com.alibaba.fastjson.JSONObject;
import com.edu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true) // 开启方法级权限
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserService userService;

    // 密码加密器（开发环境临时用明文）
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
        // 生产环境替换为：return new BCryptPasswordEncoder();
    }

    // 暴露认证管理器
    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    // 配置用户认证
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userService).passwordEncoder(passwordEncoder());
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        // 完整的链式调用：修复 exceptionHandling() 爆红问题
        http
                .cors().and() // 开启跨域
                .csrf().disable() // 关闭CSRF
                .authorizeRequests() // 权限配置开始
                .antMatchers("/**").permitAll()
//                 放行登录接口、静态资源、错误页
                .antMatchers("/api/edu/**").permitAll()
                .antMatchers("/loginServlet", "/login", "/error").permitAll()
                .antMatchers("/css/**", "/data/**", "/fonts/**",
                        "/icons-reference/**", "/img/**", "/js/**", "/vendor/**").permitAll()
                // 其他所有请求都需要认证
//                .anyRequest().authenticated()
                .and() // 闭合权限配置
                .formLogin().disable() // 关闭默认表单登录
                // 会话配置（重点：修复 maximumSessions 链式调用）
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .maximumSessions(1)
                .expiredUrl("/login")
                .and() // 必须加：闭合 maximumSessions 子配置
                .and() // 必须加：闭合 sessionManagement 主配置
                // 异常处理（彻底解决爆红）
//                .exceptionHandling()
//                .authenticationEntryPoint(authenticationEntryPoint())
//                .accessDeniedHandler(accessDeniedHandler())
//                .and() // 闭合异常处理
                .logout() // 退出登录配置
                .logoutUrl("/logout")
                .logoutSuccessHandler(logoutSuccessHandler())
                .permitAll();
    }
    private LogoutSuccessHandler logoutSuccessHandler() {
        return (request, response, authentication) -> {
            response.setContentType("application/json;charset=utf-8");
            PrintWriter out = response.getWriter();
            JSONObject result = new JSONObject();
            result.put("code", 200);
            result.put("msg", "退出成功");
            out.write(result.toString());
            out.flush();
            out.close();
        };
    }
}