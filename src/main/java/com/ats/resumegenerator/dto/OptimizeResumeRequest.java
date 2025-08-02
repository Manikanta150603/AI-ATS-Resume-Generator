package com.ats.resumegenerator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class OptimizeResumeRequest {
    @NotBlank(message = "Resume text must not be blank.")
    @Size(min = 100, max = 10000, message = "Resume text must be between 100 and 10000 characters.")
    private String resumeText;

    @NotBlank(message = "Job description must not be blank.")
    @Size(min = 30, max = 2000, message = "Job description must be between 30 and 2000 characters.")
    private String jobDescription;

    public String getResumeText() { return resumeText; }
    public void setResumeText(String resumeText) { this.resumeText = resumeText; }
    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }
}
