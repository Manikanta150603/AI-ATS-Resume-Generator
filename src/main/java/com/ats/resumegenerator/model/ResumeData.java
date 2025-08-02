package com.ats.resumegenerator.model;

public class ResumeData {
    private String text;
    // Add more fields as needed for extracted data

    public ResumeData(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
