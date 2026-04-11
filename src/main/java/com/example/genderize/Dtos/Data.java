package com.example.genderize.Dtos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.BooleanFlag;
import lombok.Builder;

import java.time.Instant;
@Builder
@lombok.Data
@JsonPropertyOrder({"name", "gender", "probability", "sample_size", "is_confident", "processed_at"})
public class Data {
    @JsonProperty("name")
    private final String name;

    @JsonProperty("gender")
    private final String gender;

    @JsonProperty("probability")
    private final double probability;

    @JsonProperty("sample_size")
    private final long sampleSize;

    @JsonProperty("is_confident")
    private final boolean confident;

    @JsonProperty("processed_at")
    private final String processedAt;

    @JsonCreator
    public Data(@JsonProperty("name") String name,
                @JsonProperty("gender") String gender,
                @JsonProperty("probability") double probability,
                @JsonProperty("sample_size") long sampleSize,
                @JsonProperty("is_confident") boolean isConfident,
                @JsonProperty("processed_at") String processedAt) {
        this.name = name;
        this.gender = gender;
        this.probability = probability;
        this.sampleSize = sampleSize;
        this.confident = isConfident;
        this.processedAt = processedAt;
    }
}
