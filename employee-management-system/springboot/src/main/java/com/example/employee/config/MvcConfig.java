package com.example.employee.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry){
        // map URL /uploads/* to local folder /uploads/"
        registry.addResourceHandler("/uploads/**").addResourceLocations("file:uploads/");
        // file: tells Spring this is a directory on disk
    }

}
