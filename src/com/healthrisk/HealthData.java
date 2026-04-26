package com.healthrisk;
import java.util.Scanner;
/**
 * Module 2: Health data input.
 * Collects BMI, blood pressure, heart rate, cholesterol, smoking, and diabetes from the console.
 */
public class HealthData {
    private int age;
    private double bmi;
    private int systolicBp;
    private int diastolicBp;
    private int heartRate;
    private int cholesterol;
    private boolean smoking;
    private boolean diabetes;
    /**
     * Prompts the user and fills all health parameters.
     */
    public void collectHealthData(Scanner scanner, int profileAge) {
        System.out.println("\n--- Health Data Input ---");
        System.out.println("Using profile age: " + profileAge + " (you may override for this assessment).");
        System.out.print("Enter age for risk assessment (or press Enter to use " + profileAge + "): ");
        String ageLine = scanner.nextLine().trim();
        if (ageLine.isEmpty()) {
            this.age = profileAge;
        } else {
            try {
                this.age = Integer.parseInt(ageLine);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age; using profile age " + profileAge + ".");
                this.age = profileAge;
            }
        }
        this.bmi = readDouble(scanner, "Enter BMI (kg/m^2): ");
        this.systolicBp = readInt(scanner, "Enter systolic blood pressure (mmHg): ");
        this.diastolicBp = readInt(scanner, "Enter diastolic blood pressure (mmHg): ");
        this.heartRate = readInt(scanner, "Enter resting heart rate (bpm): ");
        this.cholesterol = readInt(scanner, "Enter total cholesterol (mg/dL): ");
        this.smoking = readYesNo(scanner, "Do you smoke? (y/n): ");
        this.diabetes = readYesNo(scanner, "Do you have diabetes? (y/n): ");
        System.out.println("Health data recorded.");
    }
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
    private static boolean readYesNo(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("y") || line.equals("yes")) {
                return true;
            }
            if (line.equals("n") || line.equals("no")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }
    public int getAge() {
        return age;
    }
    public double getBmi() {
        return bmi;
    }
    public int getSystolicBp() {
        return systolicBp;
    }
    public int getDiastolicBp() {
        return diastolicBp;
    }
    public int getHeartRate() {
        return heartRate;
    }
    public int getCholesterol() {
        return cholesterol;
    }
    public boolean isSmoking() {
        return smoking;
    }
    public boolean hasDiabetes() {
        return diabetes;
    }
}