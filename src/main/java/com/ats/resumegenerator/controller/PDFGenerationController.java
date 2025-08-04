// package com.ats.resumegenerator.controller;

// import com.ats.resumegenerator.service.PDFGenerationService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.net.URLEncoder;
// import java.nio.charset.StandardCharsets;
// import java.util.Map;

// @RestController
// @RequestMapping("/api")
// public class PDFGenerationController {

//     private final PDFGenerationService pdfGenerationService;

//     @Autowired
//     public PDFGenerationController(PDFGenerationService pdfGenerationService) {
//         this.pdfGenerationService = pdfGenerationService;
//     }

//     @PostMapping("/generate-pdf")
//     public ResponseEntity<?> generatePDF(@RequestBody Map<String, String> payload) {
//         String content = payload.getOrDefault("content", "");
//         if (content.isBlank()) {
//             return ResponseEntity.badRequest().body("No content provided for PDF generation.");
//         }
//         try {
//             byte[] pdfBytes = pdfGenerationService.generatePDF(content);
//             String fileName = URLEncoder.encode("ATS-Optimized-Resume.pdf", StandardCharsets.UTF_8);
//             return ResponseEntity.ok()
//                     .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
//                     .contentType(MediaType.APPLICATION_PDF)
//                     .body(pdfBytes);
//         } catch (Exception e) {
//             return ResponseEntity.status(500).body("PDF generation failed: " + e.getMessage());
//         }
//     }
// }
