package com.firstclub.membership.controller;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.TierRule;
import com.firstclub.membership.domain.UserMonthlyStats;
import com.firstclub.membership.dto.UserStatsRequest;
import com.firstclub.membership.service.PlanService;
import com.firstclub.membership.service.TierService;
import com.firstclub.membership.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {
    @Autowired
    private PlanService planService;

//    private final PlanService planService;
    private final TierService tierService;
    private final UserService userService;

    public CatalogController(PlanService planService, TierService tierService, UserService userService) {
//        this.planService = planService;
        this.tierService = tierService;
        this.userService = userService;
    }

    @GetMapping("/plans")
    public ResponseEntity<List<MembershipPlan>> plans() {
        return ResponseEntity.ok(planService.getAllPlans());
    }

    @GetMapping("/tiers")
    public ResponseEntity<List<TierRule>> tiers() {
        return ResponseEntity.ok(tierService.getAllTierRules());
    }

    @PostMapping("/tiers/evaluate")
    public ResponseEntity<String> evaluateTier(@Valid @RequestBody UserStatsRequest request) {
        userService.ensureUserExists(request.userId());
        UserMonthlyStats stats = new UserMonthlyStats(
                request.userId(),
                request.ordersInMonth(),
                request.totalOrderValueInMonth(),
                request.cohort()
        );
        return ResponseEntity.ok(tierService.evaluateTier(stats).name());
    }
}
