package com.example.demo.model;

public class RankedCandidate {

    private String message;
    private int score;

    public RankedCandidate() {}

    public RankedCandidate(String message, int score) {
        this.message = message;
        this.score = score;
    }

    public String getMessage() { return message; }
    public int getScore() { return score; }

    public void setMessage(String message) { this.message = message; }
    public void setScore(int score) { this.score = score; }
}