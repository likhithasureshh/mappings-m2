package com.hospitalManagement.Hospital;

import com.hospitalManagement.Hospital.dtos.BloodGroupStats;
import com.hospitalManagement.Hospital.dtos.CPatientInfo;
import com.hospitalManagement.Hospital.dtos.IPatientInfo;
import com.hospitalManagement.Hospital.entities.Patient;
import com.hospitalManagement.Hospital.repository.PatientRepository;
import com.hospitalManagement.Hospital.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;
    @Test
    void myTests()
    {
//        List<IPatientInfo> patientInfos = patientRepository.getPatientsInformation();

//        for(IPatientInfo p : patientInfos)
//        {
//            System.out.println(p.getId());
//            System.out.println(p.getName());
//        }
//        List<CPatientInfo> cPatientInfos = patientRepository.getAllCPatientsInfo();
//        for(CPatientInfo c: cPatientInfos)
//        {
//            System.out.println(c);
//        }
//        List<BloodGroupStats> bloodGroupStats = patientRepository.getBloodGroupStats();
//        for(var b : bloodGroupStats)
//        {
//            System.out.println(b);
//        }
//        System.out.println(patientRepository.updatePatientNameById("Likitha",1L));


//        patientService.testPatientTransaction();
//        patientService.deletePatient(1L);
//        patientService.deletePatient(1L);
    List<Patient> patients = patientRepository.findAll();
    for(var p: patients)
    {
        System.out.println(p);
    }
    }

}


