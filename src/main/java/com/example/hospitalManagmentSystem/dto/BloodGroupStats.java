package com.example.hospitalManagmentSystem.dto;

import com.example.hospitalManagmentSystem.entity.enums.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {

    private final BloodGroupType bloodGroupType;

    public BloodGroupStats(BloodGroupType bloodGroupType) {
        this.bloodGroupType = bloodGroupType;
    }
}
