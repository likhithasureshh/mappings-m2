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
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String specialization;
    private String email;
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Appointments> appointmentsList = new ArrayList<>();

    @OneToOne(mappedBy = "headDoctor")
    private Department department;

    @ManyToMany
    @JoinTable
            (
                   name = "doctor_department",
                    joinColumns = @JoinColumn(name = "doctor_id"),
                    inverseJoinColumns = @JoinColumn(name = "department_id")
            )
    private List<Department> departments = new ArrayList<>();


}
