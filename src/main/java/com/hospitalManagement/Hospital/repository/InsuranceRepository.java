package com.hospitalManagement.Hospital.repository;

import com.hospitalManagement.Hospital.entities.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}