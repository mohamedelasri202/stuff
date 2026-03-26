package com.progresssoft.fx_deals.mapper;

import com.progresssoft.fx_deals.dto.DealDtoRequest;
import com.progresssoft.fx_deals.model.Deal;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DealMapper {
    Deal toEntity(DealDtoRequest dealRequestDto);
    DealDtoRequest toDto(Deal deal);
}
