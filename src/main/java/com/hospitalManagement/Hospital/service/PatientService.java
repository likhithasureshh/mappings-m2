package com.hospitalManagement.Hospital.service;

import com.hospitalManagement.Hospital.entities.Patient;
import com.hospitalManagement.Hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RestController;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
   public void testPatientTransaction()
    {
        Patient p1 = patientRepository.findById(1L).orElseThrow();
        Patient p2 = patientRepository.findById(1L).orElseThrow();
        System.out.println(p1 == p2);
        System.out.println(p1+ " "+p2);
        p1.setName("likitha");
    }

    @Transactional
    public void deletePatient(Long patientId)
    {
        Patient patient=patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
         patientRepository.delete(patient);
    }
}































