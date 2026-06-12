package com.huihua.forum.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                  // 1. 允许跨域的路径，/** 表示所有接口
                .allowedOriginPatterns("*")         // 2. 允许跨域的源（域名/端口），* 表示所有
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 3. 允许的请求方法
                .allowedHeaders("*")                // 4. 允许的请求头（包含你的 Authorization）
                .allowCredentials(true)             // 5. 是否允许携带 Cookie 等凭证
                .maxAge(3600);                      // 6. 预检请求(OPTIONS)的缓存时间(秒)
    }
}
