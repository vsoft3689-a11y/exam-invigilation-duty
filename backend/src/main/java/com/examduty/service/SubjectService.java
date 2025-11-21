package com.examduty.service;

import com.examduty.entity.Subject;
import com.examduty.exception.ResourceAlreadyExistsException;
import com.examduty.exception.ResourceNotFoundException;
import com.examduty.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {
    
    @Autowired
    private SubjectRepository subjectRepository;
    
    public Subject addSubject(Subject subject) {
        if (subjectRepository.existsByCode(subject.getCode())) {
            throw new ResourceAlreadyExistsException("Subject with code " + subject.getCode() + " already exists");
        }
        return subjectRepository.save(subject);
    }
    
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
    
    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));
    }
    
    public void deleteSubject(Long id) {
        Subject subject = getSubjectById(id);
        subjectRepository.delete(subject);
    }
    
    public List<Subject> getSubjectsByBranchYearSem(String branch, Integer year, Integer sem) {
        return subjectRepository.findByBranchAndYearAndSem(branch, year, sem);
    }
}

