package com.examduty.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "subjects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subject {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @NotBlank(message = "Subject name is required")
    @Column(name = "name", nullable = false)
    private String name;
    
    @NotBlank(message = "Subject code is required")
    @Column(name = "code", nullable = false, unique = true)
    private String code;
    
    @NotNull(message = "Year is required")
    @Column(name = "year", nullable = false)
    private Integer year;
    
    @NotNull(message = "Semester is required")
    @Column(name = "sem", nullable = false)
    private Integer sem;
    
    @NotBlank(message = "Branch is required")
    @Column(name = "branch", nullable = false)
    private String branch;
}

