package com.example.resumeScore.service.matcher;

import com.example.resumeScore.dto.SkillResponse;
import com.example.resumeScore.model.JobDescription;
import com.example.resumeScore.model.SectionType;
import com.example.resumeScore.repository.JobDescRepository;
import com.example.resumeScore.service.dictionary.SkillDictionary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ScoreChecker {
    @Autowired
    private SkillDictionary skillDictionary;
    @Autowired
    private JobDescRepository jdrepo;

    public Map<String, SkillResponse> check(Map<SectionType, List<String>> resumeSection) {
        Map<String, SkillResponse> score=new HashMap<>();
        for (String skill:skillDictionary.getSkills()){
            score.put(skill,checkBySection(resumeSection,skill));
        }
        return score;
    }


    public Map<String, SkillResponse> checkByJD(Map<SectionType, List<String>> resumeSection, int id) {
        Optional<JobDescription> jobDescription =jdrepo.findById(id);
        Map<String, SkillResponse> score=new HashMap<>();
        for (String skill: jobDescription.get().getSkills()){
            score.put(skill,checkBySection(resumeSection,skill));
        }
        return score;
    }

    private SkillResponse checkBySection(Map<SectionType, List<String>> resumeSection, String skill) {
        SkillResponse responce=new SkillResponse();
        double score = 0;
        String s = skill.toLowerCase();
        String description="";

        if (resumeSection.getOrDefault(SectionType.EXPERIENCE, List.of())
                .stream().anyMatch(line -> line.toLowerCase().contains(s))) {
            score += skillDictionary.getExperienceScore();
            description="(+)  "+skill+" is present in Experience";
        }

        if (resumeSection.getOrDefault(SectionType.PROJECTS, List.of())
                .stream().anyMatch(line -> line.toLowerCase().contains(s))) {
            score += skillDictionary.getProjectScore();
            if(description.isEmpty()){
                description="(+)  "+skill +" is present in Project ";
            }
            else {
                description+=",Project ";
            }
        }

        if (resumeSection.getOrDefault(SectionType.SKILLS, List.of())
                .stream().anyMatch(line -> line.toLowerCase().contains(s))) {
            score += skillDictionary.getSkillScore();
            if(description.isEmpty()){
                description="(+)  "+skill +" is present in Skills ";
            }
            else {
                description+=",skills ";
            }
        }
        if(description.isEmpty()){
            description="(-)  "+skill+" is not used";
        }

        responce.setScore(Math.round(score*10.0)/10.0);
        responce.setLevel(resultChecker(score));
        responce.setDescription(description);
        return responce;
    }


    private String resultChecker(double score) {
        double rounded=Math.round(score*10.0)/10.0;
        if(rounded==0){
            return "NOT PRESENT";
        }
        if(rounded<=0.3)
            return "BEGINNER ";
        if (rounded<1) {
            return "INTERMEDIATE ";
        }
        else{
            return "EXPERT ";
        }
    }
}
