package com.example.genderize.Dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorDto {
    private final String status = "error";
    private final String message;

    public ErrorDto(String message) {
        this.message = message;
    }
}
