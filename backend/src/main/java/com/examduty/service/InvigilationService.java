package com.examduty.service;

import com.examduty.dto.InvigilationRequest;
import com.examduty.entity.Invigilation;
import com.examduty.entity.Student;
import com.examduty.repository.InvigilationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InvigilationService {
    
    private static final Logger logger = LoggerFactory.getLogger(InvigilationService.class);
    
    @Autowired
    private InvigilationRepository invigilationRepository;
    
    @Autowired
    private SubjectService subjectService;
    
    @Autowired
    private FacultyService facultyService;
    
    @Autowired
    private RoomService roomService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private EmailService emailService;
    
    @Transactional
    public Invigilation assignInvigilation(InvigilationRequest request) {
        Invigilation invigilation = new Invigilation();
        
        // Fetch related entities
        invigilation.setSubject(subjectService.getSubjectById(request.getSubjectId()));
        invigilation.setFaculty(facultyService.getFacultyById(request.getFacultyId()));
        invigilation.setRoom(roomService.getRoomById(request.getRoomId()));
        invigilation.setDate(request.getDate());
        invigilation.setSession(request.getSession());
        invigilation.setStartTime(request.getStartTime());
        invigilation.setEndTime(request.getEndTime());
        invigilation.setExamType(request.getExamType());
        
        // Save invigilation
        Invigilation savedInvigilation = invigilationRepository.save(invigilation);
        
        logger.info("Invigilation saved with ID: {}", savedInvigilation.getId());
        logger.info("Subject: {} (Branch: {}, Year: {}, Sem: {})", 
            savedInvigilation.getSubject().getName(),
            savedInvigilation.getSubject().getBranch(),
            savedInvigilation.getSubject().getYear(),
            savedInvigilation.getSubject().getSem());
        
        // Send email to assigned faculty
        try {
            emailService.sendInvigilationEmailToFaculty(savedInvigilation.getFaculty(), savedInvigilation);
            logger.info("Faculty email sending initiated for: {}", savedInvigilation.getFaculty().getEmail());
        } catch (Exception e) {
            logger.error("Error initiating faculty email send: {}", e.getMessage(), e);
        }
        
        // Get selected students for email sending
        List<Student> students = null;
        if (request.getSelectedStudentIds() != null && !request.getSelectedStudentIds().isEmpty()) {
            // Send emails only to selected students
            students = studentService.getStudentsByIds(request.getSelectedStudentIds());
            logger.info("Found {} selected students to send emails to", students.size());
        } else {
            // Fallback: Get students matching subject branch, year, sem and exclude dropouts
            students = studentService.getStudentsByBranchYearSemExcludingDropouts(
                savedInvigilation.getSubject().getBranch(),
                savedInvigilation.getSubject().getYear(),
                savedInvigilation.getSubject().getSem()
            );
            logger.info("No students selected. Found {} students matching criteria (Branch: {}, Year: {}, Sem: {}, Excluding Dropouts)", 
                students != null ? students.size() : 0,
                savedInvigilation.getSubject().getBranch(),
                savedInvigilation.getSubject().getYear(),
                savedInvigilation.getSubject().getSem());
        }
        
        if (students != null && !students.isEmpty()) {
            logger.info("=== PREPARING TO SEND EMAILS TO {} STUDENTS ===", students.size());
            logger.info("Student emails to be sent to:");
            int validEmailCount = 0;
            for (Student student : students) {
                String email = student.getEmail();
                if (email != null && !email.trim().isEmpty()) {
                    validEmailCount++;
                    logger.info("  ✓ {} (ID: {}, Hallticket: {}) - Email: {}", 
                        student.getName(), student.getId(), 
                        student.getHallticket() != null ? student.getHallticket() : "N/A", 
                        email);
                } else {
                    logger.warn("  ✗ {} (ID: {}) - Email is NULL or EMPTY", 
                        student.getName(), student.getId());
                }
            }
            logger.info("Total students with valid emails: {} out of {}", validEmailCount, students.size());
            
            if (validEmailCount > 0) {
                // Send email to selected students
                try {
                    logger.info("Calling emailService.sendInvigilationEmailToStudents() with {} students", students.size());
                    emailService.sendInvigilationEmailToStudents(students, savedInvigilation);
                    logger.info("✓ Student email sending process initiated for {} students", students.size());
                } catch (Exception e) {
                    logger.error("✗✗✗ CRITICAL ERROR initiating student emails send: {}", e.getMessage(), e);
                    e.printStackTrace();
                }
            } else {
                logger.warn("✗✗✗ WARNING: No students with valid email addresses found! No emails will be sent.");
            }
        } else {
            logger.warn("✗✗✗ WARNING: No students found. No student emails will be sent.");
            logger.warn("Subject: {} | Branch: {} | Year: {} | Sem: {}", 
                savedInvigilation.getSubject().getName(),
                savedInvigilation.getSubject().getBranch(),
                savedInvigilation.getSubject().getYear(),
                savedInvigilation.getSubject().getSem());
        }
        
        return savedInvigilation;
    }
    
    public List<Invigilation> getAllInvigilations() {
        return invigilationRepository.findAll();
    }
    
    public Invigilation getInvigilationById(Long id) {
        return invigilationRepository.findById(id)
                .orElseThrow(() -> new com.examduty.exception.ResourceNotFoundException("Invigilation not found with id: " + id));
    }
}

