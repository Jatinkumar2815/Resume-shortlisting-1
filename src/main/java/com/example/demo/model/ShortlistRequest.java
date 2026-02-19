package com.example.demo.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ShortlistRequest {

    @NotBlank(message = "Skills are required")
    private String requiredSkills;

    @Min(value = 0, message = "Experience must be positive")
    private int minimumExperience;

    public ShortlistRequest() {}

    public String getRequiredSkills() { return requiredSkills; }
    public int getMinimumExperience() { return minimumExperience; }

    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public void setMinimumExperience(int minimumExperience) {
        this.minimumExperience = minimumExperience;
    }
}