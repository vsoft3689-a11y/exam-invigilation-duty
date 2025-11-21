package com.examduty.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @Column(name = "rno", nullable = true, unique = false, columnDefinition = "VARCHAR(255) DEFAULT NULL")
    private String rno;
    
    @NotBlank(message = "Student name is required")
    @Column(name = "name", nullable = false)
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
    @Column(name = "mobile", nullable = false)
    private String mobile;
    
    @NotBlank(message = "Branch is required")
    @Column(name = "branch", nullable = false)
    private String branch;
    
    @NotBlank(message = "Section is required")
    @Column(name = "section", nullable = false)
    private String section;
    
    @NotNull(message = "Year is required")
    @Column(name = "year", nullable = false)
    private Integer year;
    
    @NotNull(message = "Semester is required")
    @Column(name = "sem", nullable = false)
    private Integer sem;
    
    @NotNull(message = "Dropout status is required")
    @Column(name = "is_dropout", nullable = false)
    private Boolean isDropout = false;
    
    @Column(name = "hallticket", nullable = true, unique = true)
    private String hallticket;
}

