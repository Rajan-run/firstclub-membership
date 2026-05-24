package com.firstclub.membership.dto;

import com.firstclub.membership.domain.PlanType;
import com.firstclub.membership.domain.TierType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubscribeRequest(
        @NotBlank String userId,
        @NotNull PlanType planType,
        @NotNull TierType tierType
) {}
