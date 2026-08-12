package com.mirkamolcode.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record DevSmsData(
        @JsonProperty("sms_id")
        Integer smsId,
        @JsonProperty("request_id")
        UUID requestId,
        String status,
        @JsonProperty("parts_count")
        Integer partsCount,
        @JsonProperty("total_cost")
        Integer totalCost,
        Integer balance,
        String type
) {
}
