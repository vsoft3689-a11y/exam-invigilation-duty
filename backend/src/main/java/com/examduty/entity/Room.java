package com.examduty.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @NotBlank(message = "Room number is required")
    @Column(name = "room_no", nullable = false, unique = true)
    private String roomNo;
    
    @NotBlank(message = "Block number is required")
    @Column(name = "block_no", nullable = false)
    private String blockNo;
    
    @NotBlank(message = "Department is required")
    @Column(name = "department", nullable = false)
    private String department;
}

