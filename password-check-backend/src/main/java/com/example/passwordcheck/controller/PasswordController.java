package com.example.passwordcheck.controller;

import com.example.passwordcheck.dto.PasswordAnalytics;
import com.example.passwordcheck.dto.PasswordRequest;
import com.example.passwordcheck.dto.PasswordStrengthResponse;
import com.example.passwordcheck.service.PasswordStrengthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password")
@CrossOrigin(origins = "http://localhost:4200")
public class PasswordController {

    @Autowired
    private PasswordStrengthService passwordStrengthService;

    @PostMapping("/check")
    public ResponseEntity<PasswordStrengthResponse> checkPassword(@Valid @RequestBody PasswordRequest request) {
        PasswordStrengthResponse response = passwordStrengthService.checkPasswordStrength(request.getPassword());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/analytics")
    public ResponseEntity<PasswordAnalytics> getAnalytics() {
        PasswordAnalytics analytics = passwordStrengthService.getAnalytics();
        return ResponseEntity.ok(analytics);
    }
}
