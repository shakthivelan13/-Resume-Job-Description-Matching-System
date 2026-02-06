package com.example.resumeScore.service.matcher;

import com.example.resumeScore.service.dictionary.SkillDictionary;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SkillMatcherService {
    private SkillDictionary skillDictionary;

    public SkillMatcherService(SkillDictionary skillDictionary) {
        this.skillDictionary = skillDictionary;
    }


    public Set<String> compareWithSkills(List<String> lines) {


        Set<String> found=new HashSet<>();
        for (String line:lines){
            String lowerText=line.toLowerCase();
            for(String skill:skillDictionary.getSkills()){
                if (lowerText.contains(skill)){
                    found.add(skill);
                }
            }
        }

        return found;
    }
}
