package com.healthrisk;
/**
 * Module 3: Rule-based risk prediction from health metrics.
 * Uses BMI, blood pressure, cholesterol, heart rate, smoking, diabetes, and age.
 */
public class RiskPredictor {
    /**
     * Simple rule-based assessment:
     * - High BMI with high BP, or multiple strong risk factors → HIGH
     * - Moderate abnormalities → MEDIUM
     * - Otherwise → LOW
     */
    public RiskLevel predictRisk(HealthData data) {
        boolean highBmi = data.getBmi() >= 30;
        boolean moderateBmi = data.getBmi() >= 25 && data.getBmi() < 30;
        boolean highBp = data.getSystolicBp() >= 140 || data.getDiastolicBp() >= 90;
        boolean moderateBp =
                (data.getSystolicBp() >= 130 && data.getSystolicBp() < 140)
                        || (data.getDiastolicBp() >= 80 && data.getDiastolicBp() < 90);
        boolean highChol = data.getCholesterol() >= 240;
        boolean moderateChol = data.getCholesterol() >= 200 && data.getCholesterol() < 240;
        boolean highHr = data.getHeartRate() > 100;
        boolean elderly = data.getAge() >= 65;
        int highSignals = 0;
        int mediumSignals = 0;
        if (highBmi) {
            highSignals++;
        } else if (moderateBmi) {
            mediumSignals++;
        }
        if (highBp) {
            highSignals++;
        } else if (moderateBp) {
            mediumSignals++;
        }
        if (highChol) {
            highSignals++;
        } else if (moderateChol) {
            mediumSignals++;
        }
        if (highHr) {
            mediumSignals++;
        }
        if (data.isSmoking()) {
            highSignals++;
        }
        if (data.hasDiabetes()) {
            highSignals++;
        }
        if (elderly) {
            mediumSignals++;
        }
        // Explicit rule from specification: high BMI + high BP → high risk
        if (highBmi && highBp) {
            return RiskLevel.HIGH;
        }
        if (highSignals >= 2 || (highSignals >= 1 && mediumSignals >= 2)) {
            return RiskLevel.HIGH;
        }
        if (highSignals == 1 || mediumSignals >= 2) {
            return RiskLevel.MEDIUM;
        }
        if (mediumSignals == 1) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.LOW;
    }
}
