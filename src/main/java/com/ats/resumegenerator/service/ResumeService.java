package com.ats.resumegenerator.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.UUID;

@Service
public class ResumeService {
    public String processResume(MultipartFile file) throws IOException {
        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".pdf")) {
            throw new IllegalArgumentException("Invalid file. Only PDF files are allowed.");
        }
        // Store file temporarily
        String tempDir = System.getProperty("java.io.tmpdir");
        String tempFileName = UUID.randomUUID() + ".pdf";
        File tempFile = new File(tempDir, tempFileName);
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(file.getBytes());
        }
        // Extract text from PDF
        String text;
        try (PDDocument document = PDDocument.load(tempFile)) {
            PDFTextStripper stripper = new PDFTextStripper();
            text = stripper.getText(document);
        }
        // Delete temporary file
        Files.deleteIfExists(tempFile.toPath());
        // For demo: just return extracted text length
        return "Extracted text length: " + text.length();
    }
}
