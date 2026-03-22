package com.hospitalManagement.Hospital;

import com.hospitalManagement.Hospital.entities.Insurance;
import com.hospitalManagement.Hospital.entities.Patient;
import com.hospitalManagement.Hospital.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;
    @Test
    void testInsurance()
    {
        Insurance insurance = Insurance.builder()
                        .policyNumber("123")
                                .provider("likitha")
                                        .validUntil(LocalDate.of(2027,1,1))
                                                .build();
       Insurance insurance1 =insuranceService.assignInsuranceToPatient(insurance,1L);
       System.out.println(insurance1);
       Patient patient= insuranceService.updateInsuranceForPatient(1L);
        System.out.println(patient);
    }
}
