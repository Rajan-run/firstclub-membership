package com.firstclub.membership.domain;

import java.util.List;

public record MembershipBenefit(
        boolean freeDelivery,
        int extraDiscountPercent,
        boolean exclusiveDeals,
        boolean earlyAccess,
        boolean prioritySupport,
        List<String> exclusiveCoupons
) {}
