package com.progresssoft.fx_deals.service;

import com.progresssoft.fx_deals.dto.DealDtoRequest;
import com.progresssoft.fx_deals.exception.DealException;
import com.progresssoft.fx_deals.mapper.DealMapper;
import com.progresssoft.fx_deals.model.Deal;
import com.progresssoft.fx_deals.repository.DealRepository;
import com.progresssoft.fx_deals.service.ServiceImpl.DealServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DealServiceTest {

    @Mock
    private DealRepository dealRepository;

    @Mock
    private DealMapper dealMapper;

    @InjectMocks
    private DealServiceImpl dealService;

    private DealDtoRequest validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new DealDtoRequest();
        validRequest.setDealUniqueId("DEAL123");
        validRequest.setFromCurrencyIsoCode("USD");
        validRequest.setToCurrencyIsoCode("JOD");
        validRequest.setDealAmount(1000.0);
    }

    @Test
    void processDeal_Success() {

        when(dealRepository.existsById("DEAL123")).thenReturn(false);
        when(dealMapper.toEntity(validRequest)).thenReturn(new Deal());


        assertDoesNotThrow(() -> dealService.processDeal(validRequest));
        verify(dealRepository, times(1)).save(any(Deal.class));
    }

    @Test
    void processDeal_Fails_WhenCurrenciesAreSame() {

        validRequest.setToCurrencyIsoCode("USD");


        DealException ex = assertThrows(DealException.class, () -> dealService.processDeal(validRequest));
        assertEquals("From and To currencies cannot be the same.", ex.getMessage());
        verify(dealRepository, never()).save(any());
    }

    @Test
    void processDeal_Fails_WhenDealExists() {

        when(dealRepository.existsById("DEAL123")).thenReturn(true);


        assertThrows(DealException.class, () -> dealService.processDeal(validRequest));
        verify(dealRepository, never()).save(any());
    }
}