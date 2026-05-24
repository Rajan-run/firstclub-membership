package com.firstclub.membership.controller;

import com.firstclub.membership.dto.MembershipResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.UpdateMembershipRequest;
import com.firstclub.membership.service.MembershipService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/memberships")
public class MembershipController {
    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<MembershipResponse> subscribe(@Valid @RequestBody SubscribeRequest request) {
        return ResponseEntity.ok(membershipService.subscribe(request));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<MembershipResponse> updateMembership(
            @PathVariable String userId,
            @Valid @RequestBody UpdateMembershipRequest request
    ) {
        return ResponseEntity.ok(membershipService.changeMembership(userId, request));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<MembershipResponse> cancel(@PathVariable String userId) {
        return ResponseEntity.ok(membershipService.cancel(userId));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<MembershipResponse> getCurrent(@PathVariable String userId) {
        return ResponseEntity.ok(membershipService.getCurrentMembership(userId));
    }
}
