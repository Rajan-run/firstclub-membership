package com.firstclub.membership.domain;

import java.math.BigDecimal;
import java.util.Set;

public record TierRule(
        TierType tier,
        int minOrdersInMonth,
        BigDecimal minOrderValueInMonth,
        Set<String> eligibleCohorts,
        MembershipBenefit benefit
) {
    public boolean matches(UserMonthlyStats stats) {
        boolean cohortMatch = eligibleCohorts.isEmpty() || eligibleCohorts.contains(stats.cohort());
        return stats.ordersInMonth() >= minOrdersInMonth
                && stats.totalOrderValueInMonth().compareTo(minOrderValueInMonth) >= 0
                && cohortMatch;
    }
}
