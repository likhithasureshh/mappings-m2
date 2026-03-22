package com.hospitalManagement.Hospital;

import com.hospitalManagement.Hospital.entities.Appointments;
import com.hospitalManagement.Hospital.service.AppointmentService;
import com.hospitalManagement.Hospital.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {
    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;
    @Test
    void testAppointments()
    {
        Appointments appointments = Appointments.builder()
                .appointmentTime(LocalDateTime.now())
                .status("CREATED")
                .reason("cold and cough")
                .build();
        Appointments appointments1 =appointmentService.createNewAppointment(appointments,1L,1L);
        System.out.println(appointments1);
//        patientService.deletePatient(1L);
    }
}
