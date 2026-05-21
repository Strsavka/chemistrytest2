package com.example.chemistrytest.models;

import java.io.Serializable;
import java.util.List;

public class Test implements Serializable {
    private String title;
    private String description;
    private List<Question> questions;

    public Test(String title, String description, List<Question> questions) {
        this.title = title;
        this.description = description;
        this.questions = questions;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    public int getQuestionCount() {
        return questions != null ? questions.size() : 0;
    }
}