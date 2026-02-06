package com.example.resumeScore.service.extractor;


import com.example.resumeScore.model.SectionType;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ResumeSectionExtractor {

    private final SectionClassifier sectionClassifier;

    public ResumeSectionExtractor(SectionClassifier sectionClassifier) {
        this.sectionClassifier = sectionClassifier;
    }

    public Map<SectionType, List<String>> extractSections(List<String> lines) {

        Map<SectionType, List<String>> sections =
                new EnumMap<>(SectionType.class);

        for (SectionType type : SectionType.values()) {
            sections.put(type, new ArrayList<>());
        }

        SectionType currentSection = SectionType.UNKNOWN;

        for (String raw : lines) {
            if (raw == null) continue;

            String line = raw.trim();
            if (line.isEmpty()) continue;

            SectionType header = sectionClassifier.detectHeader(line);

            // Header switches section, but is not stored
            if (header != SectionType.UNKNOWN) {
                currentSection = header;
                continue;
            }

            // Content belongs to current section
            sections.get(currentSection).add(line);
        }

        return sections;
    }
}
