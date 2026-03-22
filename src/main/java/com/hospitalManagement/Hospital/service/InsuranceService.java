package com.hospitalManagement.Hospital.service;

import com.hospitalManagement.Hospital.entities.Insurance;
import com.hospitalManagement.Hospital.entities.Patient;
import com.hospitalManagement.Hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final PatientRepository patientRepository;

    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance,Long patientId)
    {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        return insurance;
    }

    @Transactional
    public Patient updateInsuranceForPatient(Long patientId)
    {
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(null);

        return patient;
    }
}
