package com.ats.resumegenerator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class JobDescriptionRequest {
    @NotBlank(message = "Job description must not be blank.")
    @Size(min = 30, max = 2000, message = "Job description must be between 30 and 2000 characters.")
    private String jobDescription;

    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }
}
