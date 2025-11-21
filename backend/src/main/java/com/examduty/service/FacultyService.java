package com.examduty.service;

import com.examduty.entity.Faculty;
import com.examduty.exception.ResourceAlreadyExistsException;
import com.examduty.exception.ResourceNotFoundException;
import com.examduty.repository.FacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyService {
    
    @Autowired
    private FacultyRepository facultyRepository;
    
    public Faculty addFaculty(Faculty faculty) {
        if (facultyRepository.existsByFacultyId(faculty.getFacultyId())) {
            throw new ResourceAlreadyExistsException("Faculty with ID " + faculty.getFacultyId() + " already exists");
        }
        if (facultyRepository.existsByEmail(faculty.getEmail())) {
            throw new ResourceAlreadyExistsException("Faculty with email " + faculty.getEmail() + " already exists");
        }
        return facultyRepository.save(faculty);
    }
    
    public List<Faculty> getAllFaculties() {
        return facultyRepository.findAll();
    }
    
    public Faculty getFacultyById(Long id) {
        return facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with id: " + id));
    }
    
    public Faculty updateFaculty(Long id, Faculty facultyDetails) {
        Faculty faculty = getFacultyById(id);
        
        if (facultyDetails.getMobile() != null && !facultyDetails.getMobile().isEmpty()) {
            faculty.setMobile(facultyDetails.getMobile());
        }
        
        return facultyRepository.save(faculty);
    }
    
    public void deleteFaculty(Long id) {
        Faculty faculty = getFacultyById(id);
        facultyRepository.delete(faculty);
    }
}

