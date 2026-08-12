package com.mirkamolcode.dto;

public record DevSmsResponse(
        boolean success,
        String message,
        DevSmsData data,
        String error
) {
}
