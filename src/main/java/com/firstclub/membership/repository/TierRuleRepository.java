package com.firstclub.membership.repository;

import com.firstclub.membership.domain.TierRule;
import com.firstclub.membership.domain.TierType;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TierRuleRepository {
    private final Map<TierType, TierRule> rules = new ConcurrentHashMap<>();

    public void save(TierRule rule) {
        rules.put(rule.tier(), rule);
    }

    public Optional<TierRule> findByTier(TierType tierType) {
        return Optional.ofNullable(rules.get(tierType));
    }

    public Collection<TierRule> findAll() {
        return rules.values();
    }
}
