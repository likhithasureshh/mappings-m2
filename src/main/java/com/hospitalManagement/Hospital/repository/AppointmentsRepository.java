package com.hospitalManagement.Hospital.repository;

import com.hospitalManagement.Hospital.entities.Appointments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentsRepository extends JpaRepository<Appointments, Long> {
}