package com.firstclub.membership.dto;

import com.firstclub.membership.domain.PlanType;
import com.firstclub.membership.domain.SubscriptionStatus;
import com.firstclub.membership.domain.TierType;

import java.time.LocalDateTime;

public record MembershipResponse(
        String subscriptionId,
        String userId,
        PlanType planType,
        TierType tierType,
        SubscriptionStatus status,
        LocalDateTime startAt,
        LocalDateTime expiresAt,
        LocalDateTime canceledAt,
        long version
) {}
