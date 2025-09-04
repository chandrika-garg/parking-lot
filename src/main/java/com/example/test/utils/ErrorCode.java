package com.example.test.utils;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // Example error codes
    E00("E00", "Unknown error occurred"),
    E01("E01", "Invalid request"),
    E02("E02", "User not found"),
    E03("E03", "Ticket not found"),
    E04("E04", "Agent unavailable");

    private final String code;
    private final String instantDisplayMessage;

    ErrorCode(String code, String instantDisplayMessage) {
        this.code = code;
        this.instantDisplayMessage = instantDisplayMessage;
    }

    public String getInstantDisplayMessage() {
        return instantDisplayMessage;
    }

    public String getCode() {
        return code;
    }
}
