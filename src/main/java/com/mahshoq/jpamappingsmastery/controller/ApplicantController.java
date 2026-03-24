package com.mahshoq.jpamappingsmastery.controller;


import com.mahshoq.jpamappingsmastery.dto.ApplicantRequestDto;
import com.mahshoq.jpamappingsmastery.service.ApplicantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/applicant")
public class ApplicantController {
    private final ApplicantService applicantService;

    @PostMapping
    public ResponseEntity<String> createApplicant(@RequestBody ApplicantRequestDto applicantRequestDto){
        String responseMessage = applicantService.createApplicant(applicantRequestDto);
        return ResponseEntity.ok(responseMessage);
    }
}
