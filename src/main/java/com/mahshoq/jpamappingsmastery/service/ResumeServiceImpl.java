package com.mahshoq.jpamappingsmastery.service;

import com.mahshoq.jpamappingsmastery.dto.ResumeRequestDTO;
import com.mahshoq.jpamappingsmastery.entity.Applicant;
import com.mahshoq.jpamappingsmastery.entity.Resume;
import com.mahshoq.jpamappingsmastery.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService{
    private final ResumeRepository resumeRepository;
    @Override
    public String createResume(ResumeRequestDTO resumeRequestDTO) {


         Applicant applicant = Applicant.builder()
                 .name(resumeRequestDTO.getApplicantName())
                 .email(resumeRequestDTO.getApplicantEmail())
                 .build();

        Resume resume = Resume.builder()
                .fileUrl(resumeRequestDTO.getFileUrl())
                .skills(resumeRequestDTO.getSkills())
                .applicant(applicant)
                .build();

        resumeRepository.save(resume);

        return "Resume and Applicant saved successfully";
    }
}
