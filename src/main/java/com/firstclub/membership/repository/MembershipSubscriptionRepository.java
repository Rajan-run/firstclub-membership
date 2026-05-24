package com.firstclub.membership.repository;

import com.firstclub.membership.domain.MembershipSubscription;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class MembershipSubscriptionRepository {
    private final ConcurrentMap<String, MembershipSubscription> subscriptionsByUser = new ConcurrentHashMap<>();

    public Optional<MembershipSubscription> findByUserId(String userId) {
        return Optional.ofNullable(subscriptionsByUser.get(userId));
    }

    public MembershipSubscription createIfAbsent(String userId, MembershipSubscription newSubscription) {
        return subscriptionsByUser.compute(userId, (k, existing) -> {
            if (existing == null) {
                return newSubscription;
            }
            return existing;
        });
    }

    public void upsert(MembershipSubscription subscription) {
        subscriptionsByUser.put(subscription.getUserId(), subscription);
    }
}
