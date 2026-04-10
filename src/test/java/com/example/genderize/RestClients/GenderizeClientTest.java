package com.example.genderize.RestClients;

import com.example.genderize.Dtos.GenderizeResponse;
import com.example.genderize.Exceptions.NonStringNameException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@SpringBootTest
public class GenderizeClientTest {
    @MockitoSpyBean
    GenderizeClient genderizeClient;

    @Test
    public void shouldReturnNameDetails200(){
        // Given
        String name = "James";

        // When
        GenderizeResponse response = genderizeClient.genderizeRequest(name);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getGender()).isEqualTo("male");
    }

}
