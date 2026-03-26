package com.progresssoft.fx_deals.controller;


import com.progresssoft.fx_deals.dto.DealDtoRequest;
import com.progresssoft.fx_deals.service.DealService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/deals")
@RequiredArgsConstructor
@Slf4j
public class DealController {


    private final DealService dealService;

    @PostMapping("/processDeal")
    public ResponseEntity<String> createDeal(@Valid @RequestBody DealDtoRequest dealRequestDto) {
        log.info("Received request to import deal: {}", dealRequestDto.getDealUniqueId());

        dealService.processDeal(dealRequestDto);

        log.info("Deal {} processed successfully", dealRequestDto.getDealUniqueId());
        return new ResponseEntity<>("Deal saved successfully", HttpStatus.CREATED);
    }

}
