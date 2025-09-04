package com.example.test.dto;

import com.example.test.enums.PaymentMode;
import com.example.test.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    private Long paymentId;
    private Long ticketId;
    private Long exitGateId;
    private double amount;
    private PaymentMode mode;
    private PaymentStatus status;
    private Instant createdAtUtc;
}