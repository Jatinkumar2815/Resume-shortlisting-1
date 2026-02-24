package com.example.demo.model;

import java.util.List;

public class RankedCandidate {

    private String message;
    private int score;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private int candidateExperience;

    public RankedCandidate(String message,
                           int score,
                           List<String> matchedSkills,
                           List<String> missingSkills,
                           int candidateExperience) {
        this.message = message;
        this.score = score;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
        this.candidateExperience = candidateExperience;
    }

    public String getMessage() { return message; }
    public int getScore() { return score; }
    public List<String> getMatchedSkills() { return matchedSkills; }
    public List<String> getMissingSkills() { return missingSkills; }
    public int getCandidateExperience() { return candidateExperience; }
}