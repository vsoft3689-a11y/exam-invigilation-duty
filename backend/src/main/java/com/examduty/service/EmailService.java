package com.examduty.service;

import com.examduty.config.AppConfig;
import com.examduty.entity.Faculty;
import com.examduty.entity.Invigilation;
import com.examduty.entity.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Autowired
    private AppConfig appConfig;
    
    @Async("taskExecutor")
    public void sendInvigilationEmailToFaculty(Faculty faculty, Invigilation invigilation) {
        try {
            logger.info("Attempting to send email to faculty: {} ({})", faculty.getName(), faculty.getEmail());
            
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(appConfig.getEmailFrom());
            message.setTo(faculty.getEmail());
            message.setSubject("Invigilation Duty Assignment - " + invigilation.getExamType());
            
            String emailBody = String.format(
                "Dear %s,\n\n" +
                "You have been assigned invigilation duty for the following examination:\n\n" +
                "Subject: %s (%s)\n" +
                "Exam Type: %s\n" +
                "Date: %s\n" +
                "Session: %s\n" +
                "Start Time: %s\n" +
                "End Time: %s\n" +
                "Room: %s, Block: %s\n" +
                "Department: %s\n\n" +
                "Please be present at the examination hall on time.\n\n" +
                "Thank you,\n" +
                "%s",
                faculty.getName(),
                invigilation.getSubject().getName(),
                invigilation.getSubject().getCode(),
                invigilation.getExamType(),
                invigilation.getDate(),
                invigilation.getSession(),
                invigilation.getStartTime(),
                invigilation.getEndTime(),
                invigilation.getRoom().getRoomNo(),
                invigilation.getRoom().getBlockNo(),
                invigilation.getRoom().getDepartment(),
                appConfig.getEmailFromName()
            );
            
            message.setText(emailBody);
            mailSender.send(message);
            logger.info("Email sent successfully to faculty: {} ({})", faculty.getName(), faculty.getEmail());
        } catch (MailException e) {
            logger.error("Failed to send email to faculty {} ({}): {}", 
                faculty.getName(), faculty.getEmail(), e.getMessage(), e);
            e.printStackTrace();
        } catch (Exception e) {
            logger.error("Unexpected error sending email to faculty {} ({}): {}", 
                faculty.getName(), faculty.getEmail(), e.getMessage(), e);
            e.printStackTrace();
        }
    }
    
    @Async("taskExecutor")
    public void sendInvigilationEmailToStudents(List<Student> students, Invigilation invigilation) {
        if (students == null || students.isEmpty()) {
            logger.warn("No students found to send emails to for subject: {}", 
                invigilation.getSubject().getName());
            return;
        }
        
        logger.info("=== STARTING STUDENT EMAIL SENDING ===");
        logger.info("Attempting to send emails to {} students for subject: {} ({})", 
            students.size(), invigilation.getSubject().getName(), invigilation.getSubject().getCode());
        logger.info("From email address: {}", appConfig.getEmailFrom());
        
        int successCount = 0;
        int failureCount = 0;
        int skippedCount = 0;
        
        for (Student student : students) {
            if (student == null) {
                logger.warn("Skipping null student");
                skippedCount++;
                continue;
            }
            
            String studentEmail = student.getEmail();
            if (studentEmail == null || studentEmail.trim().isEmpty()) {
                logger.warn("Skipping student {} (ID: {}) - email is null or empty", 
                    student.getName(), student.getId());
                skippedCount++;
                continue;
            }
            
            studentEmail = studentEmail.trim();
            
            try {
                logger.info("Preparing to send email to student: {} (ID: {}, Hallticket: {}, Email: {})", 
                    student.getName(), student.getId(), 
                    student.getHallticket() != null ? student.getHallticket() : "N/A", 
                    studentEmail);
                
                SimpleMailMessage message = new SimpleMailMessage();
                message.setFrom(appConfig.getEmailFrom());
                message.setTo(studentEmail);
                message.setSubject("Examination Schedule - " + invigilation.getSubject().getName());
                
                String invigilatorName = invigilation.getFaculty() != null ? invigilation.getFaculty().getName() : "Not Assigned";
                String invigilatorEmail = invigilation.getFaculty() != null ? invigilation.getFaculty().getEmail() : "N/A";
                
                // Format date nicely
                String examDate = invigilation.getDate().toString();
                String startTime = invigilation.getStartTime() != null ? invigilation.getStartTime().toString() : "N/A";
                String endTime = invigilation.getEndTime() != null ? invigilation.getEndTime().toString() : "N/A";
                
                // Calculate duration
                String duration = "N/A";
                if (invigilation.getStartTime() != null && invigilation.getEndTime() != null) {
                    long durationMinutes = java.time.Duration.between(invigilation.getStartTime(), invigilation.getEndTime()).toMinutes();
                    long hours = durationMinutes / 60;
                    long minutes = durationMinutes % 60;
                    if (hours > 0) {
                        duration = hours + " hour(s) " + (minutes > 0 ? minutes + " minute(s)" : "");
                    } else {
                        duration = minutes + " minute(s)";
                    }
                }
                
                String emailBody = String.format(
                    "Dear %s,\n\n" +
                    "This is to inform you about your upcoming examination details:\n\n" +
                    "═══════════════════════════════════════════════════════════\n" +
                    "EXAMINATION DETAILS\n" +
                    "═══════════════════════════════════════════════════════════\n\n" +
                    "Subject Name: %s\n" +
                    "Subject Code: %s\n" +
                    "Exam Type: %s\n\n" +
                    "Date: %s\n" +
                    "Session: %s\n" +
                    "Start Time: %s\n" +
                    "End Time: %s\n" +
                    "Duration: %s\n\n" +
                    "Venue Details:\n" +
                    "  Room Number: %s\n" +
                    "  Block Number: %s\n" +
                    "  Department: %s\n\n" +
                    "Invigilator Details:\n" +
                    "  Name: %s\n" +
                    "  Email: %s\n\n" +
                    "═══════════════════════════════════════════════════════════\n\n" +
                    "IMPORTANT INSTRUCTIONS:\n" +
                    "• Please be present at the examination hall 15 minutes before the scheduled start time.\n" +
                    "• Bring your hall ticket and valid ID card.\n" +
                    "• Latecomers may not be allowed to enter the examination hall.\n" +
                    "• Follow all examination rules and regulations.\n\n" +
                    "Good luck with your examination!\n\n" +
                    "Best regards,\n" +
                    "%s",
                    student.getName(),
                    invigilation.getSubject().getName(),
                    invigilation.getSubject().getCode(),
                    invigilation.getExamType(),
                    examDate,
                    invigilation.getSession(),
                    startTime,
                    endTime,
                    duration,
                    invigilation.getRoom().getRoomNo(),
                    invigilation.getRoom().getBlockNo(),
                    invigilation.getRoom().getDepartment(),
                    invigilatorName,
                    invigilatorEmail,
                    appConfig.getEmailFromName()
                );
                
                message.setText(emailBody);
                
                logger.info("Attempting to send email to: {}", studentEmail);
                
                // Send the email
                mailSender.send(message);
                successCount++;
                logger.info("✓✓✓ EMAIL SENT SUCCESSFULLY to student: {} ({})", 
                    student.getName(), studentEmail);
                
                // Small delay to avoid rate limiting (reduce from 500ms to 200ms)
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    logger.warn("Thread interrupted during delay, continuing with next email");
                }
            } catch (MailException e) {
                failureCount++;
                logger.error("✗✗✗ FAILED to send email to student {} (ID: {}, Hallticket: {}, Email: {})", 
                    student.getName(), student.getId(),
                    student.getHallticket() != null ? student.getHallticket() : "N/A", 
                    studentEmail);
                logger.error("MailException details: {} | Cause: {}", e.getMessage(), 
                    e.getCause() != null ? e.getCause().getMessage() : "No cause");
                e.printStackTrace();
            } catch (Exception e) {
                failureCount++;
                logger.error("✗✗✗ UNEXPECTED ERROR sending email to student {} (ID: {}, Hallticket: {}, Email: {})", 
                    student.getName(), student.getId(),
                    student.getHallticket() != null ? student.getHallticket() : "N/A", 
                    studentEmail);
                logger.error("Exception type: {} | Message: {} | Cause: {}", 
                    e.getClass().getName(), e.getMessage(),
                    e.getCause() != null ? e.getCause().getMessage() : "No cause");
                e.printStackTrace();
            }
        }
        
        logger.info("=== STUDENT EMAIL SENDING COMPLETED ===");
        logger.info("Final Summary - Success: {}, Failed: {}, Skipped: {}, Total: {}", 
            successCount, failureCount, skippedCount, students.size());
        
        if (successCount == 0 && failureCount > 0) {
            logger.error("CRITICAL: No emails were sent successfully to students! Please check email configuration.");
        }
    }
}

