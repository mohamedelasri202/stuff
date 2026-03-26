package com.progresssoft.fx_deals.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DealDtoRequest {

    @NotBlank(message = "Deal Unique Id is required")
    private String dealUniqueId;

    @NotBlank(message = "From Currency ISO Code is required")
    @Size(min = 3, max = 3, message = "From Currency must be exactly 3 characters (e.g., USD)")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency code must be 3 uppercase letters (e.g., USD)")
    private String fromCurrencyIsoCode;

    @NotBlank(message = "To Currency ISO Code is required")
    @Size(min = 3, max = 3, message = "Currency must be 3 characters")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency code must be 3 uppercase letters (e.g., MAD)")
    private String toCurrencyIsoCode;

    @NotNull(message = "Deal timestamp is required")
    private LocalDateTime dealTimestamp;

    @NotNull(message = "Deal Amount is required")
    @Positive(message = "Amount must be a positive number")
    private Double dealAmount;
}
