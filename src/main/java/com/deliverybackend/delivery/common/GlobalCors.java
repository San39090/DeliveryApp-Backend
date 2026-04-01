package com.deliverybackend.delivery.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class GlobalCors {
    
    @Bean
    public WebMvcConfigurer corsConfigurer(){
        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry){
                registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000","https://deliveryapp-admin-5bm3.onrender.com","https://deliveryapp-admin-stage.onrender.com","http:")
                .allowedMethods("GET","POST","PUT","PATCH")
                .allowedHeaders("*")
                .allowCredentials(true);
            }
        };
    }
}