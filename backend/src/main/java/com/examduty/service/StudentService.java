package com.examduty.service;

import com.examduty.entity.Student;
import com.examduty.exception.ResourceAlreadyExistsException;
import com.examduty.exception.ResourceNotFoundException;
import com.examduty.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    public Student addStudent(Student student) {
        // Handle rno field - if null or empty, use hallticket as fallback or generate a value
        if (student.getRno() == null || student.getRno().trim().isEmpty()) {
            // If rno is not provided, use hallticket as rno if available
            if (student.getHallticket() != null && !student.getHallticket().trim().isEmpty()) {
                student.setRno(student.getHallticket());
            } else {
                // Generate a temporary rno based on email or set a default
                // Extract prefix from email or use a default value
                String emailPrefix = student.getEmail() != null && student.getEmail().contains("@") 
                    ? student.getEmail().split("@")[0] 
                    : "STU";
                student.setRno(emailPrefix + "_" + System.currentTimeMillis());
            }
        } else {
            // Validate rno uniqueness if provided
            if (studentRepository.existsByRno(student.getRno())) {
                throw new ResourceAlreadyExistsException("Student with roll number " + student.getRno() + " already exists");
            }
        }
        
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new ResourceAlreadyExistsException("Student with email " + student.getEmail() + " already exists");
        }
        
        if (student.getHallticket() != null && !student.getHallticket().trim().isEmpty()) {
            if (studentRepository.existsByHallticket(student.getHallticket())) {
                throw new ResourceAlreadyExistsException("Student with hallticket number " + student.getHallticket() + " already exists");
            }
        }
        
        return studentRepository.save(student);
    }
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }
    
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id);
        
        if (studentDetails.getYear() != null) {
            student.setYear(studentDetails.getYear());
        }
        if (studentDetails.getSem() != null) {
            student.setSem(studentDetails.getSem());
        }
        if (studentDetails.getIsDropout() != null) {
            student.setIsDropout(studentDetails.getIsDropout());
        }
        if (studentDetails.getMobile() != null && !studentDetails.getMobile().isEmpty()) {
            student.setMobile(studentDetails.getMobile());
        }
        
        return studentRepository.save(student);
    }
    
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }
    
    public List<Student> getStudentsByBranchYearSemExcludingDropouts(String branch, Integer year, Integer sem) {
        // Make branch comparison case-insensitive
        List<Student> allStudents = studentRepository.findAll();
        return allStudents.stream()
            .filter(student -> 
                student.getBranch() != null && 
                student.getBranch().equalsIgnoreCase(branch) &&
                student.getYear() != null && 
                student.getYear().equals(year) &&
                student.getSem() != null && 
                student.getSem().equals(sem) &&
                (student.getIsDropout() == null || !student.getIsDropout()) &&
                student.getEmail() != null && 
                !student.getEmail().trim().isEmpty()
            )
            .toList();
    }
    
    public List<Student> getStudentsByHallticketRange(String fromHallticket, String toHallticket, String branch, Integer year, Integer sem) {
        // Get students by hallticket range and filter by branch, year, sem, exclude dropouts
        List<Student> allStudents = studentRepository.findAll();
        return allStudents.stream()
            .filter(student -> {
                if (student.getHallticket() == null) return false;
                
                // Check hallticket range (string comparison)
                boolean inRange = student.getHallticket().compareTo(fromHallticket) >= 0 && 
                                 student.getHallticket().compareTo(toHallticket) <= 0;
                
                if (!inRange) return false;
                
                // Check other criteria
                return student.getBranch() != null && 
                       student.getBranch().equalsIgnoreCase(branch) &&
                       student.getYear() != null && 
                       student.getYear().equals(year) &&
                       student.getSem() != null && 
                       student.getSem().equals(sem) &&
                       (student.getIsDropout() == null || !student.getIsDropout()) &&
                       student.getEmail() != null && 
                       !student.getEmail().trim().isEmpty();
            })
            .sorted((s1, s2) -> s1.getHallticket().compareTo(s2.getHallticket()))
            .toList();
    }
    
    public List<Student> getStudentsByIds(List<Long> studentIds) {
        if (studentIds == null || studentIds.isEmpty()) {
            return List.of();
        }
        return studentRepository.findByIdIn(studentIds);
    }
}

