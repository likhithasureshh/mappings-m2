package com.hospitalManagement.Hospital.entities;

import com.hospitalManagement.Hospital.enums.BloodGroupType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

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

}
