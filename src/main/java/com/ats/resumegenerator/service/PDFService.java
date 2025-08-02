package com.ats.resumegenerator.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class PDFService {
    public Map<String, Object> extractTextFromPDF(MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        if (file.isEmpty() || !file.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
            response.put("error", "Invalid file. Only PDF files are allowed.");
            return response;
        }
        if (file.getSize() > 5 * 1024 * 1024) {
            response.put("error", "File size exceeds 5MB limit.");
            return response;
        }
        String tempDir = System.getProperty("java.io.tmpdir");
        String tempFileName = UUID.randomUUID() + ".pdf";
        File tempFile = new File(tempDir, tempFileName);
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(file.getBytes());
        } catch (IOException e) {
            response.put("error", "Failed to save uploaded file.");
            return response;
        }
        String text = null;
        try (PDDocument document = PDDocument.load(tempFile)) {
            PDFTextStripper stripper = new PDFTextStripper();
            text = stripper.getText(document);
        } catch (Exception e) {
            response.put("error", "Failed to extract text. The PDF may be corrupted or invalid.");
            return response;
        } finally {
            try { Files.deleteIfExists(tempFile.toPath()); } catch (IOException ignored) {}
        }
        response.put("fileName", file.getOriginalFilename());
        response.put("fileSize", file.getSize());
        response.put("text", text);
        return response;
    }
}
