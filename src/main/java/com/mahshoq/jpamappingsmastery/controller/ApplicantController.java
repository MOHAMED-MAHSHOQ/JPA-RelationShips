package com.mahshoq.jpamappingsmastery.controller;


import com.mahshoq.jpamappingsmastery.dto.ApplicantRequestDto;
import com.mahshoq.jpamappingsmastery.dto.ApplicantResponseDto;
import com.mahshoq.jpamappingsmastery.service.ApplicantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/applicant")
public class ApplicantController {
    private final ApplicantService applicantService;

    @GetMapping
    public ResponseEntity<List<ApplicantResponseDto>> getAllApplicants(){
        List<ApplicantResponseDto> applicantResponseDtos = applicantService.getAllApplicants();
        return ResponseEntity.ok(applicantResponseDtos);
    }

    @PostMapping
    public ResponseEntity<String> createApplicant(@RequestBody ApplicantRequestDto applicantRequestDto){
        String responseMessage = applicantService.createApplicant(applicantRequestDto);
        return ResponseEntity.ok(responseMessage);
    }
}
