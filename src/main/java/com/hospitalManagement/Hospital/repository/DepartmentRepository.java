package com.hospitalManagement.Hospital.repository;

import com.hospitalManagement.Hospital.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}