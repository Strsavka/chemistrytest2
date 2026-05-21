package com.example.chemistrytest.models;

public class TestResult {
    private int id;
    private String testName;
    private int correctAnswers;
    private int totalQuestions;
    private int percentage;
    private String grade;
    private String date;

    public TestResult() {}

    public TestResult(String testName, int correctAnswers, int totalQuestions, int percentage, String grade, String date) {
        this.testName = testName;
        this.correctAnswers = correctAnswers;
        this.totalQuestions = totalQuestions;
        this.percentage = percentage;
        this.grade = grade;
        this.date = date;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }
    public int getCorrectAnswers() { return correctAnswers; }
    public void setCorrectAnswers(int correctAnswers) { this.correctAnswers = correctAnswers; }
    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
    public int getPercentage() { return percentage; }
    public void setPercentage(int percentage) { this.percentage = percentage; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}