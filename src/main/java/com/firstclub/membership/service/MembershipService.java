package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipSubscription;
import com.firstclub.membership.domain.SubscriptionStatus;
import com.firstclub.membership.dto.MembershipResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.UpdateMembershipRequest;
import com.firstclub.membership.repository.MembershipSubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MembershipService {
    private final MembershipSubscriptionRepository subscriptionRepository;
    private final PlanService planService;
    private final UserService userService;

    public MembershipService(MembershipSubscriptionRepository subscriptionRepository, PlanService planService, UserService userService) {
        this.subscriptionRepository = subscriptionRepository;
        this.planService = planService;
        this.userService = userService;
    }

    public MembershipResponse subscribe(SubscribeRequest request) {
        userService.ensureUserExists(request.userId());

        LocalDateTime now = LocalDateTime.now();
        MembershipPlan plan = planService.getPlanByType(request.planType());
        LocalDateTime expiry = now.plusDays(plan.durationDays());

        MembershipSubscription candidate = new MembershipSubscription(
                request.userId(), request.planType(), request.tierType(), now, expiry
        );
        MembershipSubscription result = subscriptionRepository.createIfAbsent(request.userId(), candidate);

        result.expireIfNeeded(now);
        if (!result.getSubscriptionId().equals(candidate.getSubscriptionId())
                && result.getStatus() == SubscriptionStatus.ACTIVE) {
            throw new IllegalStateException("User already has an active subscription");
        }

        if (result.getStatus() != SubscriptionStatus.ACTIVE) {
            subscriptionRepository.upsert(candidate);
            return toResponse(candidate);
        }

        return toResponse(result);
    }

    public MembershipResponse changeMembership(String userId, UpdateMembershipRequest request) {
        userService.ensureUserExists(userId);

        MembershipSubscription subscription = subscriptionRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("No subscription found for user: " + userId));

        MembershipPlan plan = planService.getPlanByType(request.planType());
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime newExpiry = now.plusDays(plan.durationDays());

        synchronized (subscription) {
            subscription.changePlanAndTier(request.planType(), request.tierType(), now, newExpiry);
        }
        subscriptionRepository.upsert(subscription);
        return toResponse(subscription);
    }

    public MembershipResponse cancel(String userId) {
        userService.ensureUserExists(userId);

        MembershipSubscription subscription = subscriptionRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("No subscription found for user: " + userId));

        synchronized (subscription) {
            subscription.cancel(LocalDateTime.now());
        }
        subscriptionRepository.upsert(subscription);
        return toResponse(subscription);
    }

    public MembershipResponse getCurrentMembership(String userId) {
        userService.ensureUserExists(userId);

        MembershipSubscription subscription = subscriptionRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("No subscription found for user: " + userId));

        synchronized (subscription) {
            subscription.expireIfNeeded(LocalDateTime.now());
        }
        subscriptionRepository.upsert(subscription);
        return toResponse(subscription);
    }

    private MembershipResponse toResponse(MembershipSubscription subscription) {
        return new MembershipResponse(
                subscription.getSubscriptionId(),
                subscription.getUserId(),
                subscription.getPlanType(),
                subscription.getTierType(),
                subscription.getStatus(),
                subscription.getStartAt(),
                subscription.getExpiresAt(),
                subscription.getCanceledAt(),
                subscription.getVersion()
        );
    }
}
