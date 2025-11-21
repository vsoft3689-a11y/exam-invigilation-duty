package com.examduty.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import lombok.Getter;

@Configuration
@Getter
public class AppConfig {
    
    @Value("${app.admin.default.username}")
    private String defaultAdminUsername;
    
    @Value("${app.admin.default.password}")
    private String defaultAdminPassword;
    
    @Value("${app.jwt.secret}")
    private String jwtSecret;
    
    @Value("${app.jwt.expiration}")
    private Long jwtExpiration;
    
    @Value("${app.email.from}")
    private String emailFrom;
    
    @Value("${app.email.from.name}")
    private String emailFromName;
}

