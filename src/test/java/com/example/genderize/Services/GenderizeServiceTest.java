package com.example.genderize.Services;

import com.example.genderize.Dtos.ApiResponseDto;
import com.example.genderize.Exceptions.NoPredictionException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@SpringBootTest
public class GenderizeServiceTest {

    @Autowired
    private GenderizeService genderizeService;

    @Test
    public void shouldReturnApiDtoNotNull(){
        // Given
        String name = "John";

        // When
        ApiResponseDto responseDto = genderizeService.process(name).join();

        // Then
        assertThat(responseDto).isNotNull();
        assertThat(responseDto.getData()).isNotNull();
        assertThat(responseDto.getData().getGender()).isEqualTo("male");
        assertThat(responseDto.getStatus()).isEqualTo("success");
    }

    @Test
    public void shouldThrowNoPredictionException(){
        // Given
        String name = "John123";

        // When | Then
        assertThatThrownBy(()->{genderizeService.process(name).join();})
                .cause()
                .isInstanceOf(NoPredictionException.class);
    }
}
