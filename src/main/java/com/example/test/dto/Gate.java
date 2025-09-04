package com.example.test.dto;

import com.example.test.enums.GateType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Gate {
    private Long gateId;
    private GateType type;
    private String name;
}
