package com.hospitalManagement.Hospital.service;

import com.hospitalManagement.Hospital.entities.Doctor;
import com.hospitalManagement.Hospital.repository.DoctorRepository;
import com.hospitalManagement.Hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public void deleteDoctor(Long doctorId,Long patientId)
    {
        Doctor doctor = doctorRepository.findById(1L).orElseThrow();
        patientRepository.deleteById(patientId);
        doctorRepository.deleteById(doctorId);
    }
}
