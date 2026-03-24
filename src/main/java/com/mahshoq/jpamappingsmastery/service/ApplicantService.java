package com.mahshoq.jpamappingsmastery.service;

import com.mahshoq.jpamappingsmastery.dto.ApplicantRequestDto;
import com.mahshoq.jpamappingsmastery.dto.ApplicantResponseDto;

import java.util.List;

public interface ApplicantService {
    String createApplicant(ApplicantRequestDto applicantRequestDto);

    List<ApplicantResponseDto> getAllApplicants();
}
