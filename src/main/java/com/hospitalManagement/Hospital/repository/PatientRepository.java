package com.hospitalManagement.Hospital.repository;

import com.hospitalManagement.Hospital.dtos.BloodGroupStats;
import com.hospitalManagement.Hospital.dtos.CPatientInfo;
import com.hospitalManagement.Hospital.dtos.IPatientInfo;
import com.hospitalManagement.Hospital.entities.Patient;
import com.hospitalManagement.Hospital.enums.BloodGroupType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long>
{
    @Query("select p.id as id,p.name as name from Patient p")
     List<IPatientInfo> getPatientsInformation();

    @Query("select new com.hospitalManagement.Hospital.dtos.CPatientInfo(p.id,p.name,p.email) from Patient p")
    List<CPatientInfo> getAllCPatientsInfo();

    @Query("select new com.hospitalManagement.Hospital.dtos.BloodGroupStats(p.bloodGroupType,COUNT(p)) from Patient p group by p.bloodGroupType order by COUNT(p) DESC")
    List<BloodGroupStats> getBloodGroupStats();

    @Modifying
    @Transactional
    @Query("UPDATE Patient p set p.name=:name where p.id=:id")
    int updatePatientNameById(@Param(value = "name") String name,@Param(value = "id") Long id);

    @Query("select p from Patient p LEFT JOIN FETCH p.appointmentsList")
    List<Patient> findAllPatients();
}
