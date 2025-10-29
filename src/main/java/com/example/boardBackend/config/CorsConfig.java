package com.example.boardBackend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // API 경로 전체 허용
                .allowedOrigins(
                    "http://localhost:5173",
                    "http://localhost:8081"
                ) // 고정 포트
                .allowedOriginPatterns(
                    "http://127.0.0.1:*",
                    "http://localhost:*"
                ) // 가변 포트 허용
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
