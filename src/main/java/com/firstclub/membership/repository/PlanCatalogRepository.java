package com.firstclub.membership.repository;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.PlanType;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PlanCatalogRepository {
    private final Map<PlanType, MembershipPlan> plans = new ConcurrentHashMap<>();

    public void save(MembershipPlan plan) {
        plans.put(plan.planType(), plan);
    }

    public Optional<MembershipPlan> findByType(PlanType planType) {
        return Optional.ofNullable(plans.get(planType));
    }

    public Collection<MembershipPlan> findAll() {
        return plans.values();
    }
}
