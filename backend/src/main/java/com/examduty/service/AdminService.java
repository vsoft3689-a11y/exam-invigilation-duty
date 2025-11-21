package com.examduty.service;

import com.examduty.config.AppConfig;
import com.examduty.entity.Admin;
import com.examduty.exception.ResourceNotFoundException;
import com.examduty.exception.UnauthorizedException;
import com.examduty.repository.AdminRepository;
import com.examduty.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class AdminService {
    
    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private AppConfig appConfig;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostConstruct
    public void initDefaultAdmin() {
        if (!adminRepository.existsByUsername(appConfig.getDefaultAdminUsername())) {
            Admin admin = new Admin();
            admin.setUsername(appConfig.getDefaultAdminUsername());
            admin.setPassword(passwordEncoder.encode(appConfig.getDefaultAdminPassword()));
            adminRepository.save(admin);
        }
    }
    
    public String login(String username, String password) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new UnauthorizedException("Invalid username or password"));
        
        if (!passwordEncoder.matches(password, admin.getPassword())) {
            throw new UnauthorizedException("Invalid username or password");
        }
        
        return jwtUtil.generateToken(username);
    }
    
    public Admin findByUsername(String username) {
        return adminRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with username: " + username));
    }
}

