package com.example.genderize.Services;

import com.example.genderize.Controllers.GenderizeController;
import com.example.genderize.Dtos.ApiResponseDto;
import com.example.genderize.Dtos.Data;
import com.example.genderize.Dtos.GenderizeResponse;
import com.example.genderize.Exceptions.NoPredictionException;
import com.example.genderize.RestClients.GenderizeClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
public class GenderizeService {
    private final GenderizeClient genderizeClient;
    private final Executor executor;

    Logger LOGGER = LoggerFactory.getLogger(GenderizeService.class);


    public GenderizeService(GenderizeClient genderizeClient, @Qualifier("asyncExecutor") Executor executor) {
        this.genderizeClient = genderizeClient;
        this.executor = executor;
    }

    public CompletableFuture<ApiResponseDto> process (String name){
        return CompletableFuture.supplyAsync(() -> {

            // Obtain response object from Genderize API and extract fields for processing
            GenderizeResponse response = genderizeClient.genderizeRequest(name);
            LOGGER.info("REST CLIENT SUCCESS");
            double probability = response.getProbability();
            long sampleSize = response.getCount();
            String gender = response.getGender();




            // Edge case check
            if(gender==null || sampleSize == 0){
                throw new NoPredictionException(400, "No prediction available for the provided name");
            }

            // Confidence check
            boolean isConfident = Double.compare(probability, 0.7) >= 0 && sampleSize >=100;

            // Build data DTO
            Data data = Data.builder()
                    .name(response.getName())
                    .gender(gender)
                    .probability(probability)
                    .sampleSize(sampleSize)
                    .isConfident(isConfident)
                    .processedAt(Instant.now().toString())
                    .build();

            // Build and return API response DTO
            LOGGER.info("REQUEST SUCCESS");
            return ApiResponseDto.builder()
                    .status("success")
                    .data(data)
                    .build();
        }, executor);
    }
}
