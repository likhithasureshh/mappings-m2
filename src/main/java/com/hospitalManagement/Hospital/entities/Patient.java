package com.hospitalManagement.Hospital.entities;

import com.hospitalManagement.Hospital.enums.BloodGroupType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    String email;
    @Enumerated(value = EnumType.STRING)
    BloodGroupType bloodGroupType;
    String gender;
    Integer age;
    @CreationTimestamp
    LocalDate createdAt;

    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn
    @ToString.Exclude
    private Insurance insurance;

    @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Appointments> appointmentsList = new ArrayList<>();

}
