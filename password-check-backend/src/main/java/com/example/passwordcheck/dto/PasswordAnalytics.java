package com.example.passwordcheck.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PasswordAnalytics {
    private Map<String, Integer> strengthDistribution;
    private Map<Integer, Integer> lengthDistribution;
    private Map<String, Integer> characterTypeDistribution;
    private double averageEntropy;
    private int totalPasswordsChecked;
}
