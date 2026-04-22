package com.hospital.model;

import java.time.LocalDateTime;

public class Patient {
    private String tokenNumber;
    private String name;
    private int age;
    private String department;
    private int severityLevel; // 1 (Highest Emergency) to 4 (Non-Urgent)
    private LocalDateTime arrivalTime;

    public Patient(String tokenNumber, String name, int age, String department, int severityLevel) {
        this.tokenNumber = tokenNumber;
        this.name = name;
        this.age = age;
        this.department = department;
        this.severityLevel = severityLevel;
        this.arrivalTime = LocalDateTime.now(); 
    }

    public String getTokenNumber() { return tokenNumber; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public int getSeverityLevel() { return severityLevel; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    
    @Override
    public String toString() {
        return "Token: " + tokenNumber + " | Name: " + name + " | Age: " + age + 
               " | Dept: " + department + " | Severity: " + severityLevel;
    }
}
