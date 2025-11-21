package com.examduty.controller;

import com.examduty.dto.LoginRequest;
import com.examduty.dto.LoginResponse;
import com.examduty.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        String token = adminService.login(loginRequest.getUsername(), loginRequest.getPassword());
        LoginResponse response = new LoginResponse(token, "Login successful", loginRequest.getUsername());
        return ResponseEntity.ok(response);
    }
}

