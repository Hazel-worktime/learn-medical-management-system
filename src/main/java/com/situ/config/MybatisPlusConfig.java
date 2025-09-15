package com.situ.config;

import com.baomidou.mybatisplus.extension.plugins.PaginationInterceptor;
import com.baomidou.mybatisplus.extension.plugins.PerformanceInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MybatisPlusConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(new LoginIntercepor())
                .addPathPatterns("/**")
                .excludePathPatterns("/login.html", "/loginapp.html", "/User/login", "/Client/login", "/Client/register", "/js/**", "/layui/**", "/uploads/**", "/Card/**");

    }

    @Bean
    public PaginationInterceptor paginationInterceptor() {
        return new PaginationInterceptor();
    }

    public PerformanceInterceptor performanceInterceptor() {
        return new PerformanceInterceptor();
    }
}
