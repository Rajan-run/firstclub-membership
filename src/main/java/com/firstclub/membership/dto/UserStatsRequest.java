package com.firstclub.membership.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record UserStatsRequest(
        @NotBlank String userId,
        @Min(0) int ordersInMonth,
        @NotNull @DecimalMin("0.0") BigDecimal totalOrderValueInMonth,
        @NotBlank String cohort
) {}
