package com.example.passwordcheck.service;

import com.example.passwordcheck.dto.PasswordAnalytics;
import com.example.passwordcheck.dto.PasswordStrengthResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Pattern;

@Service
public class PasswordStrengthService {

    private static final String[] COMMON_PASSWORDS = {
            "password", "123456", "password123", "admin", "qwerty",
            "letmein", "welcome", "monkey", "dragon", "master"
    };

    private static final String[] COMMON_PATTERNS = {
            "123", "abc", "qwe", "asd", "zxc", "456", "789"
    };

    private final Map<String, Integer> strengthStats = new HashMap<>();
    private final Map<Integer, Integer> lengthStats = new HashMap<>();
    private final List<Double> entropyHistory = new ArrayList<>();
    private int totalChecked = 0;

    public PasswordStrengthResponse checkPasswordStrength(String password) {
        totalChecked++;

        boolean hasUppercase = Pattern.compile("[A-Z]").matcher(password).find();
        boolean hasLowercase = Pattern.compile("[a-z]").matcher(password).find();
        boolean hasNumbers = Pattern.compile("\\d").matcher(password).find();
        boolean hasSpecialChars = Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]").matcher(password).find();
        boolean hasMinLength = password.length() >= 8;
        boolean hasNoCommonPatterns = !containsCommonPatterns(password);
        boolean hasNoSequentialChars = !hasSequentialCharacters(password);

        int entropy = calculateEntropy(password);
        entropyHistory.add((double) entropy);

        int score = calculateScore(hasUppercase, hasLowercase, hasNumbers,
                hasSpecialChars, hasMinLength, hasNoCommonPatterns,
                hasNoSequentialChars, password.length());

        String strength = getStrengthLabel(score);
        strengthStats.merge(strength, 1, Integer::sum);
        lengthStats.merge(password.length(), 1, Integer::sum);

        List<String> suggestions = generateSuggestions(hasUppercase, hasLowercase,
                hasNumbers, hasSpecialChars,
                hasMinLength, hasNoCommonPatterns,
                hasNoSequentialChars);

        long crackTimeSeconds = estimateCrackTime(entropy);
        String crackTimeHuman = formatCrackTime(crackTimeSeconds);

        return PasswordStrengthResponse.builder()
                .password(maskPassword(password))
                .score(score)
                .strength(strength)
                .hasUppercase(hasUppercase)
                .hasLowercase(hasLowercase)
                .hasNumbers(hasNumbers)
                .hasSpecialChars(hasSpecialChars)
                .hasMinLength(hasMinLength)
                .hasNoCommonPatterns(hasNoCommonPatterns)
                .hasNoSequentialChars(hasNoSequentialChars)
                .entropy(entropy)
                .suggestions(suggestions)
                .crackTimeSeconds(crackTimeSeconds)
                .crackTimeHuman(crackTimeHuman)
                .build();
    }

    public PasswordAnalytics getAnalytics() {
        Map<String, Integer> characterTypes = new HashMap<>();
        characterTypes.put("Strong", strengthStats.getOrDefault("Strong", 0));
        characterTypes.put("Medium", strengthStats.getOrDefault("Medium", 0));
        characterTypes.put("Weak", strengthStats.getOrDefault("Weak", 0));

        double avgEntropy = entropyHistory.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        return PasswordAnalytics.builder()
                .strengthDistribution(new HashMap<>(strengthStats))
                .lengthDistribution(new HashMap<>(lengthStats))
                .characterTypeDistribution(characterTypes)
                .averageEntropy(avgEntropy)
                .totalPasswordsChecked(totalChecked)
                .build();
    }

    private int calculateScore(boolean hasUppercase, boolean hasLowercase,
                               boolean hasNumbers, boolean hasSpecialChars,
                               boolean hasMinLength, boolean hasNoCommonPatterns,
                               boolean hasNoSequentialChars, int length) {
        int score = 0;

        if (hasUppercase) score += 15;
        if (hasLowercase) score += 15;
        if (hasNumbers) score += 15;
        if (hasSpecialChars) score += 20;
        if (hasMinLength) score += 10;
        if (hasNoCommonPatterns) score += 15;
        if (hasNoSequentialChars) score += 10;

        // Length bonus
        if (length >= 12) score += 15;
        else if (length >= 10) score += 10;
        else if (length >= 8) score += 5;

        return Math.min(score, 100);
    }

    private String getStrengthLabel(int score) {
        if (score >= 80) return "Strong";
        if (score >= 50) return "Medium";
        return "Weak";
    }

    private int calculateEntropy(String password) {
        int charsetSize = 0;

        if (Pattern.compile("[a-z]").matcher(password).find()) charsetSize += 26;
        if (Pattern.compile("[A-Z]").matcher(password).find()) charsetSize += 26;
        if (Pattern.compile("\\d").matcher(password).find()) charsetSize += 10;
        if (Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]").matcher(password).find()) charsetSize += 32;

        return (int) (password.length() * (Math.log(charsetSize) / Math.log(2)));
    }

    private boolean containsCommonPatterns(String password) {
        String lowerPassword = password.toLowerCase();
        return Arrays.stream(COMMON_PASSWORDS).anyMatch(lowerPassword::contains) ||
                Arrays.stream(COMMON_PATTERNS).anyMatch(lowerPassword::contains);
    }

    private boolean hasSequentialCharacters(String password) {
        for (int i = 0; i < password.length() - 2; i++) {
            char c1 = password.charAt(i);
            char c2 = password.charAt(i + 1);
            char c3 = password.charAt(i + 2);

            if ((c1 + 1 == c2 && c2 + 1 == c3) || (c1 - 1 == c2 && c2 - 1 == c3)) {
                return true;
            }
        }
        return false;
    }

    private List<String> generateSuggestions(boolean hasUppercase, boolean hasLowercase,
                                             boolean hasNumbers, boolean hasSpecialChars,
                                             boolean hasMinLength, boolean hasNoCommonPatterns,
                                             boolean hasNoSequentialChars) {
        List<String> suggestions = new ArrayList<>();

        if (!hasUppercase) suggestions.add("Add uppercase letters (A-Z)");
        if (!hasLowercase) suggestions.add("Add lowercase letters (a-z)");
        if (!hasNumbers) suggestions.add("Include numbers (0-9)");
        if (!hasSpecialChars) suggestions.add("Use special characters (!@#$%^&*)");
        if (!hasMinLength) suggestions.add("Make it at least 8 characters long");
        if (!hasNoCommonPatterns) suggestions.add("Avoid common words and patterns");
        if (!hasNoSequentialChars) suggestions.add("Avoid sequential characters (abc, 123)");

        if (suggestions.isEmpty()) {
            suggestions.add("Consider making it longer for even better security");
        }

        return suggestions;
    }

    private long estimateCrackTime(int entropy) {
        // Assuming 1 billion attempts per second
        long possibleCombinations = (long) Math.pow(2, entropy);
        return possibleCombinations / (2L * 1_000_000_000L); // Average case
    }

    private String formatCrackTime(long seconds) {
        if (seconds < 60) return seconds + " seconds";
        if (seconds < 3600) return (seconds / 60) + " minutes";
        if (seconds < 86400) return (seconds / 3600) + " hours";
        if (seconds < 31536000) return (seconds / 86400) + " days";
        return (seconds / 31536000) + " years";
    }

    private String maskPassword(String password) {
        if (password.length() <= 2) return "*".repeat(password.length());
        return password.charAt(0) + "*".repeat(password.length() - 2) + password.charAt(password.length() - 1);
    }
}
