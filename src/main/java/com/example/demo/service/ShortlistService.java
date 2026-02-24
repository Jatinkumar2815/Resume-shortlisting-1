package com.example.demo.service;

import com.example.demo.entity.EvaluationResult;
import com.example.demo.model.RankedCandidate;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.demo.repository.EvaluationResultRepository;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ShortlistService {

    private final EvaluationResultRepository repository;

    public ShortlistService(EvaluationResultRepository repository) {
        this.repository = repository;
    }

    public List<RankedCandidate> rankMultiple(String requiredSkills,
                                              int minimumExperience,
                                              MultipartFile[] resumes) {

        List<RankedCandidate> rankedList = new ArrayList<>();

        for (MultipartFile resume : resumes) {

            try {

                String resumeText;
                try (PDDocument document =
                             PDDocument.load(resume.getInputStream())) {

                    PDFTextStripper stripper = new PDFTextStripper();
                    resumeText = stripper.getText(document).toLowerCase();
                }

                int score = 0;

                List<String> matchedSkills = new ArrayList<>();
                List<String> missingSkills = new ArrayList<>();

                String[] skills = requiredSkills.toLowerCase().split(",");

                for (String skill : skills) {
                    String trimmed = skill.trim();
                    if (resumeText.contains(trimmed)) {
                        matchedSkills.add(trimmed);
                        score += 10;
                    } else {
                        missingSkills.add(trimmed);
                    }
                }

                // 🔥 Extract numeric experience using regex
                Pattern pattern =
                        Pattern.compile("(\\d+)\\s+year");
                Matcher matcher = pattern.matcher(resumeText);

                int candidateExperience = 0;

                if (matcher.find()) {
                    candidateExperience =
                            Integer.parseInt(matcher.group(1));
                }

                boolean experienceMatched =
                        candidateExperience >= minimumExperience;

                if (experienceMatched) {
                    score += 10;
                }

                boolean selected =
                        matchedSkills.size() == skills.length
                                && experienceMatched;

                String message = selected
                        ? "Congratulations! Selected."
                        : "Not Selected.";

                // 🔥 Save in DB
                EvaluationResult result =
                        new EvaluationResult(
                                resume.getOriginalFilename(),
                                score,
                                selected,
                                candidateExperience
                        );

                repository.save(result);

                rankedList.add(
                        new RankedCandidate(
                                message,
                                score,
                                matchedSkills,
                                missingSkills,
                                candidateExperience
                        )
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 🔥 Sort by score descending
        rankedList.sort((a, b) ->
                Integer.compare(b.getScore(), a.getScore()));

        return rankedList;
    }
}