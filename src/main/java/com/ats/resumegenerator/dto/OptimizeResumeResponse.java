package com.ats.resumegenerator.dto;

public class OptimizeResumeResponse {
    private String optimizedResume;
    public OptimizeResumeResponse(String optimizedResume) { this.optimizedResume = optimizedResume; }
    public String getOptimizedResume() { return optimizedResume; }
    public void setOptimizedResume(String optimizedResume) { this.optimizedResume = optimizedResume; }
}
