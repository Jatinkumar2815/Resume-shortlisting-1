package com.example.demo.controller;

import com.example.demo.model.RankedCandidate;
import com.example.demo.service.ShortlistService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LeadController {

    private final ShortlistService shortlistService;

    public LeadController(ShortlistService shortlistService) {
        this.shortlistService = shortlistService;
    }

    @PostMapping(value = "/shortlist",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public List<RankedCandidate> shortlist(
            @RequestParam("requiredSkills") String requiredSkills,
            @RequestParam("minimumExperience") int minimumExperience,
            @RequestParam("resume") MultipartFile[] resume) {

        if (resume == null || resume.length == 0) {
            throw new RuntimeException("No resumes uploaded");
        }

        return shortlistService.rankMultiple(
                requiredSkills,
                minimumExperience,
                resume
        );
    }
}