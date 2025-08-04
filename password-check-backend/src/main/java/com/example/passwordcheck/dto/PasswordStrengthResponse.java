package com.example.passwordcheck.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PasswordStrengthResponse {
    private String password;
    private int score;
    private String strength;
    private boolean hasUppercase;
    private boolean hasLowercase;
    private boolean hasNumbers;
    private boolean hasSpecialChars;
    private boolean hasMinLength;
    private boolean hasNoCommonPatterns;
    private boolean hasNoSequentialChars;
    private int entropy;
    private List<String> suggestions;
    private long crackTimeSeconds;
    private String crackTimeHuman;
}
