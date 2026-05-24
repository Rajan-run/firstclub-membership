package com.firstclub.membership.domain;

import java.math.BigDecimal;

public record MembershipPlan(
        String id,
        PlanType planType,
        int durationDays,
        BigDecimal price
) {}
