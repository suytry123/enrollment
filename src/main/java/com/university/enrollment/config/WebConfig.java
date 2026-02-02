package com.university.enrollment.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {
	@Override
	public void addCorsMappings(CorsRegistry registry) {
	    registry.addMapping("/**")
	            .allowedOriginPatterns(
	                "http://localhost:4200",
	                "http://localhost:4201",
	                "http://localhost:8080",
	                "http://10.0.2.2:8080"
	            )
	            .allowedMethods("*")        // GET, POST, PUT, DELETE, etc.
	            .allowedHeaders("*")        // allow all headers
	            .allowCredentials(true);    // allow cookies/auth if needed
	}

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
//		registry.addResourceHandler("/test/**").addResourceLocations("file:///./ext-resources/").setCachePeriod(0);
	}
	
//	@Bean
//    public StandardServletMultipartResolver multipartResolver() {
//        return new StandardServletMultipartResolver();
//    }


}
