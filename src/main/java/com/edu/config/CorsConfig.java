package com.edu.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许的前端源，这里设置为你的前端地址 http://localhost:63342
        config.addAllowedOrigin("http://localhost:63342");
        // 允许携带凭证（如cookie）
        config.setAllowCredentials(true);
        // 允许的HTTP方法，* 表示所有方法（GET、POST、PUT等）
        config.addAllowedMethod("*");
        // 允许的HTTP请求头，* 表示所有请求头
        config.addAllowedHeader("*");

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有路径生效
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}