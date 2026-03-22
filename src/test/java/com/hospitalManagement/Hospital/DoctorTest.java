package com.hospitalManagement.Hospital;

import com.hospitalManagement.Hospital.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DoctorTest {
    @Autowired
    private DoctorService doctorService;
    @Test
    void test()
    {
        doctorService.deleteDoctor(3L,1L);
    }

}
