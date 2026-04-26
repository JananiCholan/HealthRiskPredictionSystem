package com.healthrisk;
/**
 * Module 4: Recommendations based on predicted risk level.
 */
public class HealthRecommendation {
    /**
     * Builds exercise, diet, and medical advice strings for the given risk level.
     */
    public String generateRecommendation(RiskLevel level) {
        String exercise;
        String diet;
        String medical;
        switch (level) {
            case HIGH:
                exercise =
                        "Priority: consult your doctor before starting vigorous exercise. "
                                + "Begin with short daily walks (10–15 minutes) and gentle mobility work; "
                                + "increase gradually only with medical clearance.";
                diet =
                        "Follow a heart-healthy pattern: more vegetables, whole grains, and lean protein; "
                                + "limit salt, added sugar, and saturated fats. "
                                + "Consider working with a dietitian for a structured plan.";
                medical =
                        "Schedule a medical consultation soon to review blood pressure, lipids, and glucose. "
                                + "This tool is not a diagnosis; professional assessment is important.";
                break;
            case MEDIUM:
                exercise =
                        "Aim for at least 150 minutes per week of moderate activity "
                                + "(e.g. brisk walking, cycling) plus two strength sessions if able.";
                diet =
                        "Emphasize balanced meals, portion control, and reduced processed foods; "
                                + "track sodium if blood pressure is elevated.";
                medical =
                        "Plan a routine check-up within the next few months to monitor trends "
                                + "and adjust lifestyle or treatment if needed.";
                break;
            case LOW:
            default:
                exercise =
                        "Maintain regular activity: mix cardio, strength, and flexibility most days of the week.";
                diet =
                        "Keep a varied, nutrient-rich diet and stay hydrated; "
                                + "limit ultra-processed snacks and sugary drinks.";
                medical =
                        "Continue periodic wellness visits as recommended by your healthcare provider.";
                break;
        }
        return "EXERCISE:\n" + exercise + "\n\nDIET:\n" + diet + "\n\nMEDICAL:\n" + medical;
    }
}