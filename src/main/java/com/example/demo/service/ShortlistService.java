package com.example.demo.service;

import com.example.demo.model.RankedCandidate;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ShortlistService {

    public RankedCandidate rank(String requiredSkills,
                                int minimumExperience,
                                MultipartFile resume) {

        try {

            // ✅ Validate file
            if (resume == null || resume.isEmpty()) {
                throw new RuntimeException("Resume file is empty.");
            }

            if (!resume.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
                throw new RuntimeException("Only PDF files are supported.");
            }

            // ✅ Extract text from PDF
            String resumeText;
            try (PDDocument document = PDDocument.load(resume.getInputStream())) {
                PDFTextStripper stripper = new PDFTextStripper();
                resumeText = stripper.getText(document).toLowerCase();
            }

            int score = 0;
            int matchedSkills = 0;
            boolean experienceMatched = false;

            // ✅ Skill Matching
            String[] skills = requiredSkills.toLowerCase().split(",");
            for (String skill : skills) {
                String trimmedSkill = skill.trim();

                if (!trimmedSkill.isEmpty() && resumeText.contains(trimmedSkill)) {
                    score += 10;
                    matchedSkills++;
                }
            }

            // ✅ Experience Matching (basic string match)
            if (resumeText.contains(minimumExperience + " year") ||
                    resumeText.contains(minimumExperience + "+ year") ||
                    resumeText.contains(minimumExperience + " years")) {

                score += 10;
                experienceMatched = true;
            }

            // ✅ Selection Logic (Skills + Experience mandatory)
            String message;

            if (matchedSkills == skills.length && experienceMatched) {
                message = "Congratulations! Your resume got selected.";
            } else {
                message = "Sorry, your resume was not selected.";
            }

            return new RankedCandidate(message, score);

        } catch (Exception e) {
            return new RankedCandidate(
                    "Error processing resume: " + e.getMessage(),
                    0
            );
        }
    }
}