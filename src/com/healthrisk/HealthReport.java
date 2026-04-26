package com.healthrisk;
/**
 * Module 5: Formatted console report combining user profile, health data, risk, and advice.
 */
public class HealthReport {
    /**
     * Prints a full report for the current session.
     */
    public void generateReport(User user, HealthData data, RiskLevel risk, String recommendations) {
        System.out.println("\n========== HEALTH RISK REPORT ==========");
        System.out.println("--- User details ---");
        System.out.println("Name:   " + user.getName());
        System.out.println("Age:    " + user.getAge());
        System.out.println("Gender: " + user.getGender());
        System.out.println("Email:  " + user.getEmail());
        System.out.println("\n--- Health parameters (assessment) ---");
        System.out.println("Age (used for risk):     " + data.getAge());
        System.out.println("BMI:                     " + data.getBmi());
        System.out.println(
                "Blood pressure:          " + data.getSystolicBp() + "/" + data.getDiastolicBp() + " mmHg");
        System.out.println("Heart rate:              " + data.getHeartRate() + " bpm");
        System.out.println("Cholesterol:             " + data.getCholesterol() + " mg/dL");
        System.out.println("Smoking:                 " + (data.isSmoking() ? "Yes" : "No"));
        System.out.println("Diabetes:                " + (data.hasDiabetes() ? "Yes" : "No"));
        System.out.println("\n--- Predicted risk level ---");
        System.out.println(risk.name());
        System.out.println("\n--- Recommendations ---");
        System.out.println(recommendations);
        System.out.println("========================================\n");
    }
}
