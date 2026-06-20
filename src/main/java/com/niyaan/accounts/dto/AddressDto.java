package com.niyaan.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Address details")
public record AddressDto(
        @Schema(description = "City", example = "London") String city,
        @Schema(description = "Postcode", example = "EC1A 1BB") String postcode,
        @Schema(description = "Country", example = "United Kingdom") String country
) {}
