package com.example.genderize.RestClients;

import com.example.genderize.Controllers.GenderizeController;
import com.example.genderize.Dtos.GenderizeResponse;
import com.example.genderize.Exceptions.MissingNameException;
import com.example.genderize.Exceptions.NonStringNameException;
import com.example.genderize.Exceptions.UpstreamException;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.ErrorResponse;
import org.springframework.web.client.RestClient;

import java.io.IOException;

@Component
public class GenderizeClient {
    private RestClient restClient;

    Logger LOGGER = LoggerFactory.getLogger(GenderizeClient.class);


    public GenderizeClient(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("https://api.genderize.io")
                .build();

    }

    @SneakyThrows
    public GenderizeResponse genderizeRequest(String name) {
        return restClient.get()
                .uri( uriBuilder -> uriBuilder
                        .queryParam("name", name)
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::isError, this::errorHandler)
                .body(GenderizeResponse.class);
    }

    private void errorHandler(HttpRequest request, ClientHttpResponse response) throws IOException {

        LOGGER.error("REST CLIENT ERROR");
        switch (response.getStatusCode().value()){
            case 400:
                throw new MissingNameException(response.getStatusCode().value(), "Name parameter is missing");
            case 422:
                throw new NonStringNameException(response.getStatusCode().value(), "Name parameter is not a string");
            case 500:
                throw new UpstreamException(response.getStatusCode().value(), "Upstream Server Error");
        }
    }




}
