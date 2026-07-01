package com.example.sms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CorsConfig.java
 * -----------------------------------------------------
 * CORS = Cross-Origin Resource Sharing.
 *
 * Since our frontend (HTML/CSS/JS files) will usually be
 * opened directly in the browser or served on a different
 * port (e.g. http://127.0.0.1:5500) than our backend
 * (http://localhost:8080), the browser blocks requests
 * between them by default for security reasons.
 *
 * This configuration tells Spring Boot: "It's OK, allow
 * requests from any origin to reach our API." This is fine
 * for local learning projects; in production you'd restrict
 * this to your actual frontend domain.
 * -----------------------------------------------------
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                 // apply to every endpoint
                .allowedOrigins("*")                // allow any frontend origin
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}
