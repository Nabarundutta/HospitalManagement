package com.hospitalManagement.HospitalManagement.dto;

import com.hospitalManagement.HospitalManagement.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupTypeGroupDto {

    private BloodGroupType bloodGroupType;
    private Long count;

    @Override
    public String toString() {
        return "BloodGroupTypeGroupDto{" +
                "bloodGroupType=" + bloodGroupType +
                ", count=" + count +
                '}';
    }
}
