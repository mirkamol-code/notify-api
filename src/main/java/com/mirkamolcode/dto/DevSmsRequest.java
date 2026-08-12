package com.mirkamolcode.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DevSmsRequest(
        String phone,
        String message,
        String from,
        @JsonProperty("callback_url")
        String callbackUrl
) {
}
