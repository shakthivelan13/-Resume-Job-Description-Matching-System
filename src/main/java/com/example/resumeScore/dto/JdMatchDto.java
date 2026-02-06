package com.example.resumeScore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Service
public class JdMatchDto {
    String title;
    double score;
    Set<String> matchingSkill;
    Set<String> unMatchedSkill;
    double Experience;
    List<String> scorebreakdown;


}
