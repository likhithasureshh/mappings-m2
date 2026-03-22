package com.hospitalManagement.Hospital.service;

import com.hospitalManagement.Hospital.entities.Appointments;
import com.hospitalManagement.Hospital.entities.Doctor;
import com.hospitalManagement.Hospital.entities.Patient;
import com.hospitalManagement.Hospital.repository.AppointmentsRepository;
import com.hospitalManagement.Hospital.repository.DoctorRepository;
import com.hospitalManagement.Hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentsRepository appointmentsRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointments createNewAppointment(Appointments appointments ,Long patientId,Long doctorId)
    {
        Patient patient = patientRepository.findById(1L).orElseThrow();
        Doctor doctor = doctorRepository.findById(1L).orElseThrow();

        appointments.setPatient(patient);
        appointments.setDoctor(doctor);
        appointmentsRepository.save(appointments);
        return appointments;
    }
}
