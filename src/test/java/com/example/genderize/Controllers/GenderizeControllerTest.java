package com.example.genderize.Controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.asyncDispatch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@AutoConfigureMockMvc(addFilters = false)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
public class GenderizeControllerTest {
    @Autowired
    private GenderizeController genderizeController;

    @Autowired
    private MockMvc mockMvc;


    @Test
    public void shouldReturn200() throws Exception {
        // Given
        String name = "John";

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/api/classify")
                .param("name", name))
                .andExpect(request().asyncStarted())
                .andReturn();

        mockMvc.perform(asyncDispatch(mvcResult))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    public void shouldReturn422() throws Exception {
        // Given
        String name = "1234";

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/api/classify")
                        .param("name", name))
                .andExpect(status().is(422))
                .andReturn();

    }

    @Test
    public void shouldReturn400() throws Exception {
        // Given
        String name = "john";

        // When + Then
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/api/classify"))
                .andExpect(status().is(400))
                .andReturn();

    }

    @Test
    public void shouldReturn400NullRecords() throws Exception {
        // Given
        String name = "fgfsgfs";

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/api/classify")
                        .param("name", name))
                .andExpect(request().asyncStarted())
                .andReturn();

        mockMvc.perform(asyncDispatch(mvcResult))
                .andExpect(status().is(400));

    }



}
