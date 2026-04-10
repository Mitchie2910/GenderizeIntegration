package com.example.genderize.Dtos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.BooleanFlag;
import lombok.Builder;

import java.time.Instant;
@Builder
@lombok.Data
public class Data {
    private final String name;

    private final String gender;

    private final float probability;
    private final long sampleSize;
    private final boolean isConfident;
    private final String processedAt;

    @JsonCreator
    public Data(@JsonProperty("name") String name,
                @JsonProperty("gender") String gender,
                @JsonProperty("probability") float probability,
                @JsonProperty("sample_size") long sampleSize,
                @JsonProperty("is_confident") boolean isConfident,
                @JsonProperty("processed_at") String processedAt) {
        this.name = name;
        this.gender = gender;
        this.probability = probability;
        this.sampleSize = sampleSize;
        this.isConfident = isConfident;
        this.processedAt = processedAt;
    }
}
