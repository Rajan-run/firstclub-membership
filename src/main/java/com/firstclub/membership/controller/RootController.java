package com.firstclub.membership.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
// This class handles HTTP APIs.
public class RootController {

    @GetMapping("/") 
    public ResponseEntity<String> root() {
        return ResponseEntity.ok("Membership API is running");
    }
}
