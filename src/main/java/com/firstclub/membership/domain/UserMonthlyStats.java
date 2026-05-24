package com.firstclub.membership.domain;

import java.math.BigDecimal;

public record UserMonthlyStats(
        String userId,
        int ordersInMonth,
        BigDecimal totalOrderValueInMonth,
        String cohort
) {}
