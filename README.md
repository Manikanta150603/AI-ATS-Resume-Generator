# ATS Resume Generator

AI-ATS-Resume-Generator is a modern, AI-powered resume optimization tool built with Spring Boot (backend) and a responsive HTML/JS frontend. Instantly generate an ATS-optimized, beautifully formatted resume for any job application: simply upload your existing resume, paste the target job description (JD), and add custom instructions. Leveraging Google Gemini AI, the application rewrites and enhances your resume in seconds—tailoring it for job relevance, ATS compatibility, and increased interview chances. Key features include grouped technical and soft skills, live inline resume editing, stylish PDF export, and a fast, database-free setup.

---

## Features

- **PDF Resume Upload**: Extracts text from uploaded PDF resumes using Apache PDFBox.
- **AI-Powered Optimization**: Integrates with Google Gemini to rewrite and optimize your resume for ATS and job relevance.
- **Custom Instructions**: Add extra guidance for the AI (e.g., emphasize leadership, remove a skill, etc).
- **Grouped Skills**: Technical skills are grouped by category; soft skills shown as professional sentences.
- **Live Resume Editor**: Inline, paper-styled editor for easy manual tweaks before saving or exporting.
- **Beautiful PDF Export**: Download your resume as a styled, ATS-friendly PDF using pdfmake.
- **Responsive UI**: Works great on desktop and mobile.
- **No Database**: In-memory processing, no persistence required.
- **CORS Enabled**: Ready for frontend-backend integration.

---

## Endpoints

- `POST /api/resume/upload` — Upload a PDF resume and extract text.
- `POST /api/optimize-resume` — Optimize resume with Gemini AI using resume text, job description, and optional instructions.

---

## Requirements

- Java 17+
- Maven
- Google Gemini API Key (set as `GEMINI_API_KEY` in environment or `application.properties`)

---

## Running Locally

1. **Clone the repo**
   ```sh
   git clone <your-repo-url>
   cd Resume\ App
   ```

2. **Set your Gemini API key**
   - In `src/main/resources/application.properties`:
     ```
     GEMINI_API_KEY=your-api-key-here
     ```
   - Or set as an environment variable.

3. **Start the backend**
   ```sh
   mvn spring-boot:run
   ```

4. **Frontend**
   - Open `src/main/resources/static/index.html` in your browser (served by Spring Boot).

---

## Usage

1. **Upload Resume**: Drag & drop or select your PDF.
2. **Paste Job Description**: Copy the full JD from the job post.
3. **(Optional) Add Instructions**: Guide the AI (e.g., “Add my latest project, remove X skill”).
4. **Generate**: Click “Generate ATS-Optimized Resume”.
5. **Edit**: Use the inline editor to tweak any section.
6. **Download/Preview**: Export your resume as a PDF or preview it.

---

## Customization

- **Skill Grouping**: Controlled by the Gemini prompt and backend schema.
- **Styling**: Edit `index.html` CSS for branding or layout changes.
- **PDF Export**: Uses `pdfmake` for client-side, text-based PDF generation (ATS-friendly, selectable, and visually consistent). The PDF content and layout are built by the `buildPdfMakeDocDefinition()` function before being passed to pdfmake.

---

## Troubleshooting

- **API Key Issues**: Make sure `GEMINI_API_KEY` is set and valid.
- **PDF Extraction Errors**: Only PDF files are supported; max size 5MB.
- **CORS/Network**: The backend enables CORS for local development.

---

## License

MIT (or your preferred license)

---

## Credits

- Built with Spring Boot, Apache PDFBox, pdfmake, Font Awesome, and Google Gemini.
