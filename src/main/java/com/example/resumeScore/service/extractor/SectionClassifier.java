package com.example.resumeScore.service.extractor;

import com.example.resumeScore.model.SectionType;
import org.springframework.stereotype.Service;

@Service
public class SectionClassifier {

    public SectionType detectHeader(String line) {

        String text = line.trim().toLowerCase();

        if (text.isEmpty()) return SectionType.UNKNOWN;

        if (text.matches("^(summary|profile|career objective|objective)$"))
            return SectionType.SUMMARY;

        if (text.matches("^(skills|technical skills|assets|tech stack)$"))
            return SectionType.SKILLS;

        if (text.matches("^(projects?|academic projects?)$"))
            return SectionType.PROJECTS;

        if (text.matches("^(education|academic background)$"))
            return SectionType.EDUCATION;

        if (text.matches("^(experience|work experience|professional experience)$"))
            return SectionType.EXPERIENCE;

        return SectionType.UNKNOWN;
    }
}
