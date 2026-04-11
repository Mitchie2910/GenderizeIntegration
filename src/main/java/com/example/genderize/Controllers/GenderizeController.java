package com.example.genderize.Controllers;

import com.example.genderize.Dtos.ApiResponseDto;
import com.example.genderize.Services.GenderizeService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@Validated
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GenderizeController {
    private final GenderizeService genderizeService;

    Logger LOGGER = LoggerFactory.getLogger(GenderizeController.class);

    public GenderizeController(GenderizeService genderizeService) {
        this.genderizeService = genderizeService;
    }

    @GetMapping("/classify")
    public CompletableFuture<ResponseEntity<ApiResponseDto>> classify(
            @RequestParam(value = "name")
            @NotBlank(message = "Name cannot be blank")
            @Pattern(regexp = "^[a-zA-Z]+$", message = "name must contain only letters")
            String name
    ){
        return genderizeService.process(name)
                .thenApply(apiResponseDto -> ResponseEntity
                        .status(HttpStatus.OK)
                        .body(apiResponseDto));
    }
}
