// src/main/java/com/example/parking/service/FlatHourlyPricing.java
package com.example.test.service;

import java.time.Duration;

public class FlatHourlyPricing implements PricingStrategy {
    private final double base;    // e.g., 20
    private final double perHour; // e.g., 30

    public FlatHourlyPricing(double base, double perHour) {
        this.base = base;
        this.perHour = perHour;
    }

    @Override
    public double computeAmount(Duration dwell) {
        long minutes = Math.max(0, dwell.toMinutes());
        long hours = (minutes + 59) / 60; // round up
        return base + perHour * hours;
    }
}
