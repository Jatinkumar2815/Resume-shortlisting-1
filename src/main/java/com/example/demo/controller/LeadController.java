package com.example.demo.controller;

import com.example.demo.model.RankedCandidate;
import com.example.demo.service.ShortlistService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")   // ✅ prevents CORS issues
public class LeadController {

    private final ShortlistService shortlistService;

    public LeadController(ShortlistService shortlistService) {
        this.shortlistService = shortlistService;
    }

    @PostMapping(value = "/shortlist", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public RankedCandidate shortlist(
            @RequestParam("requiredSkills") String requiredSkills,
            @RequestParam("minimumExperience") int minimumExperience,
            @RequestParam("resume") MultipartFile resume) throws Exception {

        if (resume == null || resume.isEmpty()) {
            throw new RuntimeException("Resume file is missing or empty");
        }

        return shortlistService.rank(requiredSkills, minimumExperience, resume);
    }
}