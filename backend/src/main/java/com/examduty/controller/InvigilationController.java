package com.examduty.controller;

import com.examduty.dto.InvigilationRequest;
import com.examduty.entity.Invigilation;
import com.examduty.service.InvigilationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invigilations")
@CrossOrigin(origins = "*")
public class InvigilationController {
    
    @Autowired
    private InvigilationService invigilationService;
    
    @PostMapping
    public ResponseEntity<Invigilation> assignInvigilation(@Valid @RequestBody InvigilationRequest request) {
        Invigilation savedInvigilation = invigilationService.assignInvigilation(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedInvigilation);
    }
    
    @GetMapping
    public ResponseEntity<List<Invigilation>> getAllInvigilations() {
        List<Invigilation> invigilations = invigilationService.getAllInvigilations();
        return ResponseEntity.ok(invigilations);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Invigilation> getInvigilationById(@PathVariable Long id) {
        Invigilation invigilation = invigilationService.getInvigilationById(id);
        return ResponseEntity.ok(invigilation);
    }
}

