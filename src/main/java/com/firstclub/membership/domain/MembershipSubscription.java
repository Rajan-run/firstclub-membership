package com.firstclub.membership.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class MembershipSubscription {
    private final String subscriptionId;
    private final String userId;
    private PlanType planType;
    private TierType tierType;
    private SubscriptionStatus status;
    private LocalDateTime startAt;
    private LocalDateTime expiresAt;
    private LocalDateTime canceledAt;
    private long version;

    public MembershipSubscription(String userId, PlanType planType, TierType tierType, LocalDateTime startAt, LocalDateTime expiresAt) {
        this.subscriptionId = UUID.randomUUID().toString();
        this.userId = userId;
        this.planType = planType;
        this.tierType = tierType;
        this.status = SubscriptionStatus.ACTIVE;
        this.startAt = startAt;
        this.expiresAt = expiresAt;
        this.version = 0L;
    }

    public synchronized void changePlanAndTier(PlanType newPlanType, TierType newTierType, LocalDateTime now, LocalDateTime newExpiry) {
        ensureActive(now);
        this.planType = newPlanType;
        this.tierType = newTierType;
        this.expiresAt = newExpiry;
        this.version++;
    }

    public synchronized void cancel(LocalDateTime now) {
        ensureActive(now);
        this.status = SubscriptionStatus.CANCELED;
        this.canceledAt = now;
        this.version++;
    }

    public synchronized void expireIfNeeded(LocalDateTime now) {
        if (this.status == SubscriptionStatus.ACTIVE && this.expiresAt.isBefore(now)) {
            this.status = SubscriptionStatus.EXPIRED;
            this.version++;
        }
    }

    private void ensureActive(LocalDateTime now) {
        expireIfNeeded(now);
        if (status != SubscriptionStatus.ACTIVE) {
            throw new IllegalStateException("Subscription is not active. Current status: " + status);
        }
    }

    public String getSubscriptionId() { return subscriptionId; }
    public String getUserId() { return userId; }
    public PlanType getPlanType() { return planType; }
    public TierType getTierType() { return tierType; }
    public SubscriptionStatus getStatus() { return status; }
    public LocalDateTime getStartAt() { return startAt; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
    public LocalDateTime getCanceledAt() { return canceledAt; }
    public long getVersion() { return version; }
}
