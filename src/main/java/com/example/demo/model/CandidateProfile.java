package com.example.demo.model;

public class CandidateProfile {

    private String name;
    private String skills;
    private int experience;
    private String location;

    public CandidateProfile() {}

    public CandidateProfile(String name, String skills, int experience, String location) {
        this.name = name;
        this.skills = skills;
        this.experience = experience;
        this.location = location;
    }

    public String getName() { return name; }
    public String getSkills() { return skills; }
    public int getExperience() { return experience; }
    public String getLocation() { return location; }

    public void setName(String name) { this.name = name; }
    public void setSkills(String skills) { this.skills = skills; }
    public void setExperience(int experience) { this.experience = experience; }
    public void setLocation(String location) { this.location = location; }
}