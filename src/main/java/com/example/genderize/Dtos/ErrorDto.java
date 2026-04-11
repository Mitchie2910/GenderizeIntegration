package com.example.genderize.Dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonPropertyOrder({"status", "message"})
public class ErrorDto {
    private final String status = "error";
    private final String message;

    public ErrorDto(String message) {
        this.message = message;
    }
}
