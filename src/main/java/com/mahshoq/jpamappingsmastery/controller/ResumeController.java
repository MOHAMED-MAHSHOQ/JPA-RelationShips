package com.mahshoq.jpamappingsmastery.controller;

import com.mahshoq.jpamappingsmastery.dto.ResumeRequestDTO;
import com.mahshoq.jpamappingsmastery.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/resume")
public class ResumeController {
    private final ResumeService resumeService;

    @PostMapping
    public ResponseEntity<String> createNewResume(@RequestBody ResumeRequestDTO resumeRequestDTO){
        String responseMessage =  resumeService.createResume(resumeRequestDTO);
        return ResponseEntity.ok(responseMessage);
    }

}
