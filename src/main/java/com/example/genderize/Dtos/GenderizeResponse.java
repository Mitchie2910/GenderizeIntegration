package com.example.genderize.Dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class GenderizeResponse {
    @JsonProperty("count")
    private final long count;

    @JsonProperty("name")
    private final String name;

    @JsonProperty("gender")
    private final String gender;

    @JsonProperty("country_id")
    private final String countryId;

    @JsonProperty("probability")
    private final double probability;
}