// src/main/java/com/example/parking/service/PricingStrategy.java
package com.example.test.service;

import java.time.Duration;

public interface PricingStrategy {
    double computeAmount(Duration dwell);
}
