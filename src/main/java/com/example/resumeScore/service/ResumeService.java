package com.example.resumeScore.service;


import com.example.resumeScore.dto.JdMatchDto;
import com.example.resumeScore.dto.SkillsResponceDto;
import com.example.resumeScore.model.JobDescription;
import com.example.resumeScore.repository.JobDescRepository;
import com.example.resumeScore.service.extractor.PdfLineExtractor;
import com.example.resumeScore.model.SectionType;
import com.example.resumeScore.service.extractor.ResumeSectionExtractor;
import com.example.resumeScore.service.matcher.CalculateExperienceYear;
import com.example.resumeScore.service.matcher.JobDescriptionMatcher;
import com.example.resumeScore.service.matcher.ScoreChecker;
import com.example.resumeScore.service.matcher.SkillMatcherService;
import com.example.resumeScore.dto.SkillResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class ResumeService {
    @Autowired
    private PdfLineExtractor pdfLineExtractor;
    @Autowired
    private ResumeSectionExtractor resumeSectionExtractor;
    @Autowired
    private ScoreChecker scoreChecker;
    @Autowired
    private CalculateExperienceYear calculateExperienceYear;
    @Autowired
    private SkillMatcherService skillMatcherService;
    @Autowired
    private JobDescriptionMatcher jobDescriptionMatcher;
    @Autowired
    private JobDescRepository jobDescRepository;



    public List<String> text(MultipartFile file) throws IOException, Exception {
        return pdfLineExtractor.extractLines(file);
    }

    public Map<SectionType, List<String>> resumeSection(MultipartFile file) throws Exception {
        List<String> text=pdfLineExtractor.extractLines(file);
        return resumeSectionExtractor.extractSections(text);
    }


    public SkillsResponceDto skillList(MultipartFile file) throws Exception {
        List<String> text=pdfLineExtractor.extractLines(file);

        Set<String> matchedSkills=skillMatcherService.compareWithSkills(text);
        return new SkillsResponceDto(matchedSkills, matchedSkills.size());

    }




    public Map<String, SkillResponse> checkSkillScore(MultipartFile file) throws Exception {
        Map<SectionType, List<String>> resumeSection= resumeSection(file);
        Map<String, SkillResponse> checkedScore=scoreChecker.check(resumeSection);
        return checkedScore;
    }

    public Map<String, Double> checkExperience(MultipartFile file) throws Exception {
        Map<SectionType, List<String>> resumeSection= resumeSection(file);
        Double years=calculateExperienceYear.calculateExperienceYears(resumeSection.get(SectionType.EXPERIENCE));
        Map<String, Double> calculatedYear=new HashMap<>();
        calculatedYear.put("Experience",years);
        return calculatedYear;
    }


    public JdMatchDto jdCheck(MultipartFile file, int id) throws Exception {
        Map<SectionType, List<String>> resumeSection=resumeSection(file);
        Double years=calculateExperienceYear.calculateExperienceYears(resumeSection.get(SectionType.EXPERIENCE));
        Map<String, SkillResponse> skills=scoreChecker.checkByJD(resumeSection,id);

        JdMatchDto jdMatchDto=jobDescriptionMatcher.matchSkill(skills,id,years);
        return jdMatchDto;
    }

    public void addJd(JobDescription jd) {
        jobDescRepository.save(jd);
    }
}
