package com.ats.resumegenerator.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

@Service
public class AIOptimizationService {

    private static final Logger logger = LoggerFactory.getLogger(AIOptimizationService.class);

    @Value("${GEMINI_API_KEY}")
    private String apiKey;

    private static final String GEMINI_ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent";

    public Map<String, Object> optimizeResume(String resumeText, String jobDescription, String instructions) {
        Map<String, Object> result = new HashMap<>();
        try {
            // Debug logging for API key
            if (apiKey == null || apiKey.isEmpty()) {
                logger.error("GEMINI_API_KEY is null or empty. Please check application.properties or environment variables.");
                result.put("error", "AI Optimization failed: GEMINI_API_KEY is not configured.");
                return result;
            } else {
                logger.debug("Using API Key (first 10 chars): {}", apiKey.substring(0, Math.min(apiKey.length(), 10)));
            }

            // Prompt engineering for ATS optimization
            String prompt = 
"You are an expert ATS resume optimizer.\n" +
"IMPORTANT: You must respond ONLY with a single valid JSON object. Do NOT include any Markdown, code blocks, formatting, explanations, comments, or ANY text before or after the JSON. Do NOT use asterisks, brackets, or template placeholders. Do NOT wrap the JSON in any way.\n" +
"If you output anything other than a single JSON object, it will BREAK the application.\n" +
"\n" +
"IMPORTANT: For each experience and project, you MUST:\n" +
"- Aggressively integrate relevant keywords, technical skills, and tools from the provided job description.\n" +
"- Expand each responsibility with detailed actions, technologies used, and measurable impact where possible.\n" +
"- Use action verbs and industry-standard terminology.\n" +
"- Avoid generic or minimal statements. Be specific about your contributions, methods, and results.\n" +
"- Ensure the content is highly optimized for ATS and recruiter readability.\n" +
"\n" +
"When describing experience, always mention:\n" +
"- The frameworks, languages, and tools used\n" +
"- The type of projects and business impact\n" +
"- Any collaboration, leadership, or process improvement\n" +
"- Achievements, metrics, or outcomes (if available)\n" +
"\n" +
"For example, instead of:\n" +
"\"Worked on Java development and MySQL database management.\"\n" +
"Write:\n" +
"\"Developed Java applications using Spring Boot, implemented RESTful APIs, and managed databases with MySQL, resulting in improved data access efficiency and system reliability.\"\n" +
"\n" +
"The JSON object MUST match this schema (example):\n" +
"{\n" +
"  \"fullName\": string,\n" +
"  \"contactInfo\": string, // MUST include all contact details present in the resume: email, mobile number, LinkedIn, GitHub (links or usernames), and any other contact method found. Do not omit any if present.\n" +
"  \"summary\": string,\n" +
"  \"technicalSkills\": {\n" +
"    \"Programming Languages\": [string],\n" +
"    \"Web Technologies\": [string],\n" +
"    \"Tools\": [string],\n" +
"    \"Databases\": [string],\n" +
"    \"Operating Systems\": [string]\n" +
"    // ...other relevant groups\n" +
"  },\n" +
"  \"softSkills\": [\n" +
"    \"Quick learner with adaptability to new technologies and frameworks\",\n" +
"    \"Excellent problem-solving skills and logical reasoning abilities\",\n" +
"    \"Good communication skills and ability to work in collaborative environments\",\n" +
"    \"Eagerness to learn cloud technologies, DevOps practices, and modern development tools\"\n" +
"    // ...other soft skill sentences\n" +
"  ],\n" +
"  \"experience\": [{\n" +
"    \"role\": string,\n" +
"    \"company\": string,\n" +
"    \"duration\": string,\n" +
"    \"responsibilities\": [string]\n" +
"  }],\n" +
"  \"education\": [\n" +
"    {\n" +
"      \"degree\": string, // e.g., 'BTech', 'Diploma', 'SSC', etc.\n" +
"      \"specialization\": string, // e.g., 'Mechanical Engineering', can be blank if not specified\n" +
"      \"institution\": string,\n" +
"      \"year\": string,\n" +
"      \"score\": string // e.g., '8.2 CGPA', '91%', can be blank if not specified\n" +
"    }\n" +
"    // Repeat for each education entry found in the resume\n" +
"  ],\n" +
"  \"certifications\": [string],\n" +
"  \"projects\": [{\n" +
"    \"title\": string,\n" +
"    \"description\": string\n" +
"  }],\n" +
"  \"languages\": [string],\n" +
"  \"additionalInfo\": string\n" +
"}\n" +
"\n" +
"IMPORTANT for contactInfo: If the resume contains a mobile number, email, LinkedIn, GitHub (link or username), or any other contact method, you MUST extract and include ALL of them in the contactInfo field. Never omit any contact method present in the resume.\n" +
"IMPORTANT: The above JSON is only an example of the structure. DO NOT copy these example values. Extract and use only the actual values found in the provided resume. If any field is missing in the resume, return it as an empty string, but always include all fields as shown.\n" +
"Do NOT combine degree and specialization into a single field.\n" +
"REPEAT: Output ONLY the JSON object above. DO NOT add any text, Markdown, or formatting before or after the JSON.\n" +
"\nJob Description:\n" + jobDescription +
(instructions != null && !instructions.trim().isEmpty() ? "\nUser Instructions:\n" + instructions.trim() : "") +
"\nResume:\n" + resumeText +
"\n\nOptimized Resume (REMEMBER: JSON ONLY, NO TEXT):";

            // Prepare request body for Gemini
            Map<String, Object> contentMap = new HashMap<>();
            contentMap.put("role", "user");
            contentMap.put("parts", Collections.singletonList(Collections.singletonMap("text", prompt)));
            List<Object> contents = Collections.singletonList(contentMap);
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("contents", contents);

            // Set up HTTP headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            // Gemini API uses 'key' query parameter, not Bearer token for API key authentication
            // headers.setBearerAuth(apiKey); // This line is incorrect for API key authentication

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            RestTemplate restTemplate = new RestTemplate();

            String requestUrl = GEMINI_ENDPOINT + "?key=" + apiKey;
            logger.debug("Calling Gemini API at URL: {}", requestUrl);

            ResponseEntity<Map> response = restTemplate.exchange(
                    requestUrl,
                    HttpMethod.POST,
                    entity,
                    Map.class
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                // Parse Gemini response
                Map body = response.getBody();
                List candidates = (List) body.get("candidates");
                if (candidates != null && !candidates.isEmpty()) {
                    Map first = (Map) candidates.get(0);
                    Map content = (Map) first.get("content");
                    List parts = (List) content.get("parts");
                    if (parts != null && !parts.isEmpty()) {
                        Map part = (Map) parts.get(0);
                        String optimizedResume = (String) part.get("text");
                        result.put("optimizedResume", optimizedResume);
                        return result;
                    }
                }
                result.put("error", "Gemini API did not return any candidates.");
            } else {
                result.put("error", "Gemini API error: " + response.getStatusCode());
            }
        } catch (HttpClientErrorException e) {
            logger.error("HTTP Client Error calling Gemini API: {}\nResponse Body: {}", e.getStatusCode(), e.getResponseBodyAsString());
            result.put("error", "AI Optimization failed: " + e.getStatusCode() + ": " + e.getResponseBodyAsString());
        } catch (Exception e) {
            logger.error("AI Optimization failed: {}", e.getMessage(), e);
            result.put("error", "AI Optimization failed: " + e.getMessage());
        }
        return result;
    }
}

