package com.example.genderize.Dtos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;

@Builder
@lombok.Data
@JsonPropertyOrder({"status", "data"})
public class ApiResponseDto {
    private final String status;
    private final Data data;

    @JsonCreator
    public ApiResponseDto(@JsonProperty("status") String status,
                          @JsonProperty("data") Data data) {
        this.status = status;
        this.data = data;
    }
}
