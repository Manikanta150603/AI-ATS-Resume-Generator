# User Guide: ATS Resume Generator

This guide will help you quickly install and use the ATS Resume Generator application.

---

## 🚀 Quick Installation & Setup

1. **Download the Project**
   - Download or clone the project files to your computer.

2. **Get Your Gemini API Key and Project ID**
   - Go to [Google AI Studio API Keys](https://aistudio.google.com/apikey).
   - Click the **"Create API key"** button.
   - Scroll down to find your **API Key** and **Project ID**.
   - Copy both values.

3. **Configure Your API Key and Project ID**
   - Open the file: `src/main/resources/application.properties` in your project.
   - Paste your credentials like this:
     ```
     GEMINI_API_KEY=your-api-key-here
     GEMINI_PROJECT_ID=your-project-id-here
     ```
   - Save the file.

4. **Run the Application**
   - Go to the file: `src/main/java/com/ats/resumegenerator/ResumeGeneratorApplication.java`
   - Run this file (you can use your IDE or the command line with `mvn spring-boot:run`).

5. **Open the App in Your Browser**
   - Open your web browser (e.g., Chrome, Edge).
   - Go to: [http://localhost:8080/](http://localhost:8080/)
   - The ATS Resume Generator app will load and is ready to use!

---

## 📝 How to Use

- **Upload Resume**: Click "Choose File" or drag & drop your PDF resume.
- **Paste Job Description**: Copy and paste the job description from the job posting.
- **Add Instructions (Optional)**: Enter any special instructions for the AI.
- **Generate**: Click the "Generate ATS-Optimized Resume" button.
- **Edit**: Use the editor to make changes if needed.
- **Download/Preview**: Download your new, optimized resume as a PDF or preview it.

---

If you have any questions, check the README or open an issue in the repository.
