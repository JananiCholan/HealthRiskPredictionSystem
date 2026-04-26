package com.healthrisk;
import java.util.Scanner;
/**
 * Entry point: wires registration/login, health input, risk prediction, recommendations, and report.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserAuth userAuth = new UserAuth(scanner);
        RiskPredictor riskPredictor = new RiskPredictor();
        HealthRecommendation recommendationEngine = new HealthRecommendation();
        HealthReport report = new HealthReport();
        System.out.println("===== Health Risk Prediction System =====");
        System.out.println("Console-based assessment (not a substitute for medical advice).\n");
        User currentUser = null;
        while (currentUser == null) {
            System.out.println("Choose an option:");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1-3): ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    userAuth.registerUser();
                    break;
                case "2":
                    currentUser = userAuth.loginUser();
                    break;
                case "3":
                    System.out.println("Goodbye.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        HealthData healthData = new HealthData();
        healthData.collectHealthData(scanner, currentUser.getAge());
        RiskLevel risk = riskPredictor.predictRisk(healthData);
        String advice = recommendationEngine.generateRecommendation(risk);
        report.generateReport(currentUser, healthData, risk, advice);
        scanner.close();
        System.out.println("Session complete.");
    }
}
