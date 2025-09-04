package com.example.test.dto;

import com.example.test.enums.TicketStatus;
import com.example.test.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {
    private Long ticketId;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private Long spotId;
    private Long entryGateId;
    private Instant entryTimeUtc;
    private TicketStatus status;
    private String idempotencyKey; // nullable
}