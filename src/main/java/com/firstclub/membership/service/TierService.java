package com.firstclub.membership.service;

import com.firstclub.membership.domain.TierRule;
import com.firstclub.membership.domain.TierType;
import com.firstclub.membership.domain.UserMonthlyStats;
import com.firstclub.membership.repository.TierRuleRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class TierService {
    private final TierRuleRepository tierRuleRepository;

    public TierService(TierRuleRepository tierRuleRepository) {
        this.tierRuleRepository = tierRuleRepository;
    }

    public List<TierRule> getAllTierRules() {
        return tierRuleRepository.findAll().stream()
                .sorted(Comparator.comparing(TierRule::minOrdersInMonth))
                .toList();
    }

    public TierType evaluateTier(UserMonthlyStats stats) {
        List<TierRule> sortedByStrictness = tierRuleRepository.findAll().stream()
                .sorted(Comparator
                        .comparing(TierRule::minOrdersInMonth)
                        .thenComparing(TierRule::minOrderValueInMonth)
                        .reversed())
                .toList();

        return sortedByStrictness.stream()
                .filter(rule -> rule.matches(stats))
                .map(TierRule::tier)
                .findFirst()
                .orElse(TierType.SILVER);
    }
}
