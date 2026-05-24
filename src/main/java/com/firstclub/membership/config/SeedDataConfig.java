package com.firstclub.membership.config;

import com.firstclub.membership.domain.*;
import com.firstclub.membership.repository.PlanCatalogRepository;
import com.firstclub.membership.repository.TierRuleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Configuration
public class SeedDataConfig {

    @Bean
    CommandLineRunner seed(PlanCatalogRepository planRepo, TierRuleRepository tierRepo) {
        return args -> {
            planRepo.save(new MembershipPlan("PLAN_MONTHLY", PlanType.MONTHLY, 30, new BigDecimal("199.00")));
            planRepo.save(new MembershipPlan("PLAN_QUARTERLY", PlanType.QUARTERLY, 90, new BigDecimal("499.00")));
            planRepo.save(new MembershipPlan("PLAN_YEARLY", PlanType.YEARLY, 365, new BigDecimal("1599.00")));

            tierRepo.save(new TierRule(
                    TierType.SILVER,
                    0,
                    BigDecimal.ZERO,
                    Set.of(),
                    new MembershipBenefit(true, 5, true, false, false, List.of("SILVER5"))
            ));

            tierRepo.save(new TierRule(
                    TierType.GOLD,
                    5,
                    new BigDecimal("5000"),
                    Set.of("LOYAL_USERS", "NEW_CITY_LAUNCH"),
                    new MembershipBenefit(true, 10, true, true, false, List.of("GOLD10", "EARLYGOLD"))
            ));

            tierRepo.save(new TierRule(
                    TierType.PLATINUM,
                    12,
                    new BigDecimal("15000"),
                    Set.of("VIP", "LOYAL_USERS"),
                    new MembershipBenefit(true, 15, true, true, true, List.of("PLAT15", "FLASHVIP"))
            ));
        };
    }
}
