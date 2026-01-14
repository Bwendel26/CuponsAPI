package com.brunoFernandes.CuponsAPI.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CouponRequest(
        @NotBlank(message = "code is required!")
        String code,
        @NotBlank(message = "description is required!")
        String description,
        @NotNull(message = "Discount value is required!")
        @DecimalMin(value = "0.5", message = "Discount value must be at least 0.5")
        BigDecimal discountValue,
        @NotNull(message = "Expiration date is required")
        @Future(message = "Expiration date must be in the future")
        LocalDate expirationDate
) {

}