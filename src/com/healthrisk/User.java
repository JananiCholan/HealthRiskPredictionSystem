package com.healthrisk;
/**
 * Represents a registered user in the Health Risk Prediction System.
 * Holds profile and credential fields used after login.
 */
public class User {
    private final String name;
    private final int age;
    private final String gender;
    private final String email;
    private final String password;
    public User(String name, int age, String gender, String email, String password) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.password = password;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }
    public String getEmail() {
        return email;
    }
    /** Used only for authentication; not exposed in reports as plain text in production systems. */
    public String getPassword() {
        return password;
    }
}
