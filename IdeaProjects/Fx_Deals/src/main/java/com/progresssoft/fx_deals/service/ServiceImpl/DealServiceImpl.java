package com.progresssoft.fx_deals.service.ServiceImpl;


import com.progresssoft.fx_deals.dto.DealDtoRequest;
import com.progresssoft.fx_deals.exception.DealException;
import com.progresssoft.fx_deals.mapper.DealMapper;
import com.progresssoft.fx_deals.model.Deal;
import com.progresssoft.fx_deals.repository.DealRepository;
import com.progresssoft.fx_deals.service.DealService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class DealServiceImpl implements DealService {

    private final DealRepository dealRepository;
    private final DealMapper dealMapper;

    @Override
    public void processDeal(DealDtoRequest dealRequestDto) {
        String dealId = dealRequestDto.getDealUniqueId();

        log.info("Starting validation for Deal ID: {}", dealId);


        if (dealRequestDto.getFromCurrencyIsoCode().equalsIgnoreCase(dealRequestDto.getToCurrencyIsoCode())) {
            log.warn("Validation failed for Deal ID {}: From and To currencies are the same ({})",
                    dealId, dealRequestDto.getFromCurrencyIsoCode());
            throw new DealException("From and To currencies cannot be the same.");
        }


        if (dealRepository.existsById(dealId)) {
            log.warn("Import failed: Deal ID {} already exists in the database.", dealId);
            throw new DealException("Deal with ID " + dealId + " has already been imported.");
        }


        Deal deal = dealMapper.toEntity(dealRequestDto);


        try {
            dealRepository.save(deal);
            log.info("Successfully persisted Deal ID: {}", dealId);
        } catch (Exception e) {
            log.error("Database error while saving Deal ID {}: {}", dealId, e.getMessage());
            throw new DealException("System error: Could not save deal to the warehouse.");
        }
    }}
