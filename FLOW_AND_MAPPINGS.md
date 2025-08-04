# Application Flow & Mapping Guide

This document explains how each major operation works in the app, what code is called, how frontend and backend communicate, what libraries are used, and any important implementation notes.

---

## 1. **Uploading a Resume (PDF)**

**User Action:**  
- User clicks "Choose File" or drags a PDF into the upload box.

**Frontend:**
- `index.html` JavaScript function: `handleResumeFile(file)`
  - Validates file type and size.
  - Uses `XMLHttpRequest` to POST the PDF to `/api/resume/upload`.

**Backend:**
- Endpoint: `POST /api/resume/upload` (ResumeController)
  - Receives the PDF, extracts text using **Apache PDFBox**.
  - Returns extracted text as JSON.

**Libraries Used:**  
- Apache PDFBox (Java, backend)

**Common Issues & Solutions:**  
- Only PDF files are accepted (max 5MB).
- If you see “Extraction failed”, check the PDF file’s content or format.

---

## 2. **Generating an ATS-Optimized Resume**

**User Action:**  
- User pastes a job description, (optionally) adds instructions, and clicks **"Generate ATS-Optimized Resume"**.

**Frontend:**
- Button: `<button id="generateBtn" onclick="generateResume()">`
- Function: `generateResume()`
  - Collects resume text, job description, and instructions.
  - Sends a `POST` request to `/api/optimize-resume` with this data.

**Backend:**
- Endpoint: `POST /api/optimize-resume` (AIOptimizationController)
  - Method: `optimizeResume(String resumeText, String jobDescription, String instructions)`
  - Calls `AIOptimizationService.optimizeResume(...)`
    - Builds a prompt for **Google Gemini** (AI) including resume, job description, and user instructions.
    - Sends the prompt via HTTP to Gemini API.
    - Parses the JSON response for the optimized resume content.
    - Returns the new, structured resume data to the frontend.

**Frontend (continued):**
- After receiving the optimized resume data, the frontend's `generateResume()` function calls `renderResumeDisplay(data)`.
- The `renderResumeDisplay(data)` function takes the new resume data and updates the main resume display area (`#resumeContainer`) with all sections (name, contact, summary, grouped skills, experience, education, etc.) shown in a clean, styled format.
- This ensures the user immediately sees the optimized resume and can proceed to edit or export as needed.


**Gemini Prompt:**  
- The prompt instructs Gemini to output a JSON object with grouped technical skills, soft skills as sentences, and ATS-optimized experience, education, etc.

**Libraries Used:**  
- Spring Boot (REST API)
- Google Gemini (external API, via HTTP)

**Common Issues & Solutions:**  
- If API key is missing or invalid, backend returns an error.
- If Gemini output is not valid JSON, backend handles and reports the error.

---

## 3. **Editing the Resume**

**User Action:**  
- User clicks the **"✏️ Edit Resume"** button.

**Frontend:**
- Button triggers: `renderResumeEditor(resumeData)`
- Function: `renderResumeEditor(data)`
  - Renders an editable, paper-styled resume with all sections as `contenteditable` fields.
  - Supports grouped technical skills, soft skills, experience, education, etc.
- User edits fields, then clicks **"Save Changes"**.
- Function: `saveResume()`
  - Collects all edited content, including grouped skills.
  - Updates the global `resumeData` object.
  - Calls `renderResumeDisplay(resumeData)` to show the updated resume.

**Libraries Used:**  
- Pure JavaScript, HTML, CSS (no external libraries for editing)

**Common Issues & Solutions:**  
- If changes are not saved, check for JavaScript errors in the console.
- Grouped skills require special logic to collect categories and skills.

---

## 4. **Downloading/Exporting the Resume as PDF**

**User Action:**  
- User clicks **"📥 Download PDF"**.

**Frontend:**
- Button triggers: `downloadResume()`
- Function: `downloadResume()`
  - Clones the resume HTML into a hidden div.
  - Uses **pdfmake** to generate a true text-based, ATS-friendly PDF.
  - The PDF document structure and styling are built by the `buildPdfMakeDocDefinition()` function before passing to pdfmake.

**Libraries Used:**  
- `pdfmake` (JavaScript, frontend)

**Common Issues & Solutions:**  
- **Header left gap in PDF:**  
  - The PDF export sometimes added extra space on the left side of the header.
  - **Solution:**  
    - Added this CSS nudge before export:  
      ```js
      pdfResume.style.transform = 'translateX(-8px)';
      ```
    - This line shifts the PDF content to remove the unwanted gap.
- For best results, use Chrome or Edge browsers.

---

## 5. **Library Usage & Notes**

- **Apache PDFBox:**  
  - Used for extracting text from PDF resumes on the backend.
  - Add as a Maven dependency in `pom.xml`.

- **Spring Boot:**  
  - Handles REST API endpoints and service logic.
  - No database is used; everything is in-memory.

- **Google Gemini API:**  
  - Requires a valid API key and project ID.
  - Set these in `application.properties` or as environment variables:
    ```
    GEMINI_API_KEY=your-api-key
    GEMINI_PROJECT_ID=your-project-id
    ```

- **pdfmake:**  
  - Used in the frontend to export resumes as styled, text-based PDFs.
    <script src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.2.7/pdfmake.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.2.7/vfs_fonts.js"></script>
  - **Note:** pdfmake replaced html2pdf.js for ATS-friendly, selectable, and more visually consistent PDF output.
  - If you see formatting issues, adjust CSS or use the `transform` trick as above.

---

## 6. **General Troubleshooting**

- Always keep your API keys secret; never commit them to GitHub.
- If the app fails to start, check your Java version and API key settings.
- If PDF export looks wrong, check for CSS issues or browser compatibility.

---

## 7. **Summary of Key Functions and Mappings**

| User Action       | Frontend Function         | HTTP Method | Backend Endpoint          | Backend Method                        | AI/Library Involved      |
|-------------------|--------------------------|-------------|--------------------------|---------------------------------------|--------------------------|
| Upload Resume     | handleResumeFile         | POST        | /api/resume/upload       | ResumeController.uploadResume         | Apache PDFBox            |
| Generate Resume   | generateResume           | POST        | /api/optimize-resume     | AIOptimizationController.optimizeResume → AIOptimizationService.optimizeResume | Google Gemini API        |
| Edit Resume       | renderResumeEditor, saveResume | -           | -                        | -                                     | -                        |
| Download as PDF   | downloadResume, buildPdfMakeDocDefinition | -           | -                        | -                                     | pdfmake                 |

---

If you need to debug or extend any part of this flow, start by checking the function and endpoint mappings above. For any library-specific problems, refer to their official documentation or the troubleshooting notes in this file.
