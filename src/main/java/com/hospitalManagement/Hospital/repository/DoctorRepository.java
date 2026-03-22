package com.hospitalManagement.Hospital.repository;

import com.hospitalManagement.Hospital.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}