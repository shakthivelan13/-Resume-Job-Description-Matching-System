package com.example.resumeScore.dto;

import org.springframework.stereotype.Service;

@Service
public class SkillResponse {
    private double score;
    private String level;
    private String description;

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
