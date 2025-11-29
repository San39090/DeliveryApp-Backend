package com.deliverybackend.delivery.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("*")  // ✅ allow all origins (only for testing)
                        .allowedMethods("*")  // ✅ allow all HTTP methods
                        .allowedHeaders("*")  // ✅ allow all headers
                        .allowCredentials(false);
            }
        };
    }
}
