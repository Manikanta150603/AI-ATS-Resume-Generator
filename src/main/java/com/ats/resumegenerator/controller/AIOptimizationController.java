package com.ats.resumegenerator.controller;

import com.ats.resumegenerator.service.AIOptimizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api")
public class AIOptimizationController {

    private final AIOptimizationService aiOptimizationService;

    @Autowired
    public AIOptimizationController(AIOptimizationService aiOptimizationService) {
        this.aiOptimizationService = aiOptimizationService;
    }

    @PostMapping("/optimize-resume")
    public ResponseEntity<?> optimizeResume(@RequestBody Map<String, String> payload) {
        String resumeText = payload.getOrDefault("resumeText", "");
        String jobDescription = payload.getOrDefault("jobDescription", "");
        String instructions = payload.getOrDefault("instructions", "");
        if (resumeText.isBlank() || jobDescription.isBlank()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Both resumeText and jobDescription are required.");
            return ResponseEntity.badRequest().body(error);
        }
        Map<String, Object> result = aiOptimizationService.optimizeResume(resumeText, jobDescription, instructions);
        if (result.containsKey("error")) {
            return ResponseEntity.status(502).body(result);
        }
        return ResponseEntity.ok(result);
    }
}
