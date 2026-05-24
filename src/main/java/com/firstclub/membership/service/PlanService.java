package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.PlanType;
import com.firstclub.membership.repository.PlanCatalogRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class PlanService {
    private final PlanCatalogRepository planCatalogRepository;

    public PlanService(PlanCatalogRepository planCatalogRepository) {
        this.planCatalogRepository = planCatalogRepository;
    }

    public List<MembershipPlan> getAllPlans() {
        return planCatalogRepository.findAll().stream()
                .sorted(Comparator.comparing(MembershipPlan::durationDays))
                .toList();
    }

    public MembershipPlan getPlanByType(PlanType planType) {
        return planCatalogRepository.findByType(planType)
                .orElseThrow(() -> new IllegalArgumentException("Plan not found for type: " + planType));
    }
}
