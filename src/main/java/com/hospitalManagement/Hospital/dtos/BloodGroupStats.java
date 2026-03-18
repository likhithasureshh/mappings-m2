package com.hospitalManagement.Hospital.dtos;

import com.hospitalManagement.Hospital.enums.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {
    private final BloodGroupType bloodGroupType;
    private final Long count;
}
