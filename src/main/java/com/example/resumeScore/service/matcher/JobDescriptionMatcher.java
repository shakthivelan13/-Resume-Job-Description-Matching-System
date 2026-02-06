package com.example.resumeScore.service.matcher;

import com.example.resumeScore.dto.JdMatchDto;
import com.example.resumeScore.dto.SkillResponse;
import com.example.resumeScore.model.JobDescription;

import com.example.resumeScore.repository.JobDescRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
@Service
public class JobDescriptionMatcher {
    @Autowired
    JobDescRepository jobDescRepository;
    @Autowired
    JdMatchDto jdMatchDto;

    public JdMatchDto matchSkill(Map<String, SkillResponse> skills, int id, double years) {

        Optional<JobDescription> jd = jobDescRepository.findById(id);

        Set<String> resumeSkills = skills.keySet();

        Set<String> matchingSkills = new HashSet<>();
        Set<String> unMatchedSkill= new HashSet<>();
        List<String> scoreBreakdown=new ArrayList<>();

        for (String skill:resumeSkills){
            if(skills.get(skill).getScore()>0){
                matchingSkills.add(skill);
            }
            else {
                unMatchedSkill.add(skill);
            }
            String details=skills.get(skill).getDescription();
            scoreBreakdown.add(details);
        }


        //to add year difference in discription
        scoreBreakdown.add(yearDifferenceCalculate(years,jd.get().getExperience()));


        jdMatchDto.setMatchingSkill(matchingSkills);
        jdMatchDto.setUnMatchedSkill(unMatchedSkill);
        jdMatchDto.setTitle(jd.get().getTitle());
        jdMatchDto.setScorebreakdown(scoreBreakdown);
        jdMatchDto.setExperience(years);


        jdMatchDto.setScore(Math.round(findScore(skills)*100.0)/100.0);
        return jdMatchDto;
    }



    private double findScore(Map<String, SkillResponse> skills) {
        double score=0;

        Set<String> resumeSkills = skills.keySet();

        double total=resumeSkills.size()*20;

        for (String skill:resumeSkills){
            score+=skills.get(skill).getScore();
        }

        double finalScore=score/total*100;

        return finalScore;

    }

    private String yearDifferenceCalculate(double years,double jdYear) {
        double yearDifference=0;
        if(years>jdYear){
            yearDifference=years-jdYear;
            return "Experience is "+yearDifference+" year more than JobDescription";
        }
        else if (years<jdYear){
            yearDifference=jdYear-years;
            return "Experience is "+yearDifference+" year less than JobDescription";
        }
        return "Experience Matched";
    }


}
