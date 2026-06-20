package com.niyaan.accounts.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Standard API envelope")
public record ApiResponse<T>(
        @Schema(description = "HTTP status code") int status,
        @Schema(description = "Response payload") T data,
        @Schema(description = "Error message, present only on failure") String error,
        @Schema(description = "Response timestamp") Instant timestamp
) {

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(200, data, null, Instant.now());
    }

    public static <T> ApiResponse<T> error(int status, String message) {
        return new ApiResponse<>(status, null, message, Instant.now());
    }
}
