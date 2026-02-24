package com.example.demo.entity;



import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class EvaluationResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String resumeName;
    private int score;
    private boolean selected;
    private int experience;

    private LocalDateTime evaluatedAt = LocalDateTime.now();

    public EvaluationResult() {}

    public EvaluationResult(String resumeName,
                            int score,
                            boolean selected,
                            int experience) {
        this.resumeName = resumeName;
        this.score = score;
        this.selected = selected;
        this.experience = experience;
    }

    // getters & setters
}