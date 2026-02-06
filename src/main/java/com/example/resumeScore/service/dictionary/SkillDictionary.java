package com.example.resumeScore.service.dictionary;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillDictionary {

    public static final List<String> skills=List.of(
            "java","sql","springboot","react","python","kafka","spring boot"
    );

    public List<String> getSkills(){
        return skills;
    }

    public double getExperienceScore(){
        return 10;
    }
    public double getProjectScore(){
        return 6;
    }
    public double getSkillScore(){
        return 4;
    }



}
