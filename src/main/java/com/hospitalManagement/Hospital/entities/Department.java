package com.hospitalManagement.Hospital.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private LocalDateTime createdAt;
    @OneToOne
    @JoinColumn
    private Doctor headDoctor;

    @ManyToMany(mappedBy = "departments")
    private List<Doctor> doctors = new ArrayList<>();



}
