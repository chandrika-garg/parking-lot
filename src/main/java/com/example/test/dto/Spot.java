package com.example.test.dto;

import com.example.test.enums.SpotStatus;
import com.example.test.enums.SpotType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Spot {
    private Long spotId;
    private Long floorId;
    private SpotType type;
    private SpotStatus status;
    private String vehicleNumber; // when occupied
}