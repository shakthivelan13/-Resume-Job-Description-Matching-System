package com.example.resumeScore.controller;

import com.example.resumeScore.dto.JdMatchDto;
import com.example.resumeScore.dto.SkillsResponceDto;
import com.example.resumeScore.model.JobDescription;
import com.example.resumeScore.service.extractor.PdfLineExtractor;
import com.example.resumeScore.model.SectionType;
import com.example.resumeScore.service.ResumeService;
import com.example.resumeScore.dto.SkillResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class ResumeController {

    @Autowired
    private PdfLineExtractor pdfLineExtractor;
    private ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello World";
    }

    @PostMapping("/text")
    public List<String> text(@RequestParam("file") MultipartFile file) throws IOException, Exception {
        return resumeService.text(file);
    }

    @PostMapping("/resumeSection")
    public Map<SectionType, List<String>> resumeSection(@RequestParam("file") MultipartFile file) throws Exception {
        return resumeService.resumeSection(file);
    }

    @PostMapping("/skillsList")
    public SkillsResponceDto skillList(@RequestParam("file") MultipartFile file) throws IOException, Exception {
        return resumeService.skillList(file);
    }

    @PostMapping("/skillScore")
    public Map<String, SkillResponse> checkSkillScore(@RequestParam("file") MultipartFile file) throws Exception {
        return resumeService.checkSkillScore(file);
    }
    @PostMapping("/ExperienceYear")
    public Map<String,Double> checkExperience(@RequestParam("file") MultipartFile file) throws Exception {
        return resumeService.checkExperience(file);
    }

    @PostMapping("/jdmatch/{id}")
    public JdMatchDto jdCheck(@RequestParam("file") MultipartFile file,@PathVariable int id) throws Exception {
        return resumeService.jdCheck(file,id);
    }

    @PostMapping("/addJD")
    public void addJd(@RequestBody JobDescription jd){
        resumeService.addJd(jd);
    }


}
