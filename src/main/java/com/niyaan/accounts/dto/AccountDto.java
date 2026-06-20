package com.niyaan.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Account details")
public record AccountDto(
        @Schema(description = "Unique account identifier", example = "1") Long id,
        @Schema(description = "Account holder name", example = "Alice Johnson") String name,
        @Schema(description = "Company name", example = "Acme Ltd") String company,
        @Schema(description = "Registered address") AddressDto address
) {}
