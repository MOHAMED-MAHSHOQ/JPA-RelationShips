package com.mahshoq.jpamappingsmastery.service;

import com.mahshoq.jpamappingsmastery.dto.ApplicantRequestDto;
import com.mahshoq.jpamappingsmastery.entity.Applicant;
import com.mahshoq.jpamappingsmastery.entity.Resume;
import com.mahshoq.jpamappingsmastery.repository.ApplicantRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicantServiceImpl implements ApplicantService {
    private final ApplicantRepository applicantRepository;
    @Override
    public String createApplicant(ApplicantRequestDto applicantRequestDto) {
        Applicant applicant = Applicant.builder()
                .name(applicantRequestDto.getApplicantName())
                .email(applicantRequestDto.getApplicantEmail())
                .build();

        Resume resume = Resume.builder()
                .fileUrl(applicantRequestDto.getFileUrl())
                .skills(applicantRequestDto.getSkills())
                .build();

        resume.setApplicant(applicant);

        applicantRepository.save(applicant);

        return "Applicant and Course Added Successfully";
    }
}
