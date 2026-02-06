package com.example.resumeScore.dto;

import java.util.Set;

public class SkillsResponceDto {
    private Set<String> extractedskills;
    private int count;

    public SkillsResponceDto(Set<String> extractedskills, int count) {
        this.extractedskills = extractedskills;
        this.count = count;
    }

    public Set<String> getExtractedskills() {
        return extractedskills;
    }

    public int getCount() {
        return count;
    }
}
