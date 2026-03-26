package com.progresssoft.fx_deals.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.progresssoft.fx_deals.dto.DealDtoRequest;
import com.progresssoft.fx_deals.service.DealService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DealController.class)
class DealControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DealService dealService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createDeal_Success_Returns201() throws Exception {

        DealDtoRequest request = new DealDtoRequest();
        request.setDealUniqueId("DEAL-001");
        request.setFromCurrencyIsoCode("USD");
        request.setToCurrencyIsoCode("JOD");
        request.setDealTimestamp(LocalDateTime.now());
        request.setDealAmount(1500.0);

        mockMvc.perform(post("/api/deals/processDeal")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    void createDeal_InvalidData_Returns400() throws Exception {

        DealDtoRequest invalidRequest = new DealDtoRequest();
        invalidRequest.setDealUniqueId(""); // @NotBlank fails
        invalidRequest.setDealAmount(-10.0); // @Positive fails


        mockMvc.perform(post("/api/deals/processDeal")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }
}