package com.mahshoq.jpamappingsmastery.service;

import com.mahshoq.jpamappingsmastery.dto.ApplicantRequestDto;
import com.mahshoq.jpamappingsmastery.dto.ApplicantResponseDto;
import com.mahshoq.jpamappingsmastery.dto.ProjectRequestDto;
import com.mahshoq.jpamappingsmastery.entity.Applicant;
import com.mahshoq.jpamappingsmastery.entity.Resume;
import com.mahshoq.jpamappingsmastery.repository.ApplicantRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicantServiceImpl implements ApplicantService {
    private final ApplicantRepository applicantRepository;
    @Override
    public String createApplicant(ApplicantRequestDto applicantRequestDto) {
        Applicant applicant = Applicant.builder()
                .name(applicantRequestDto.getApplicantName())
                .email(applicantRequestDto.getApplicantEmail())
                .projects(applicantRequestDto.getProjects() != null ? applicantRequestDto.getProjects().stream()
                        .map(projectRequestDto -> {
                            new ProjectRequestDto();
                            projectRequestDto.setDescription(projectRequestDto.getDescription());
                            projectRequestDto.setTitle(projectRequestDto.getTitle());
                            return null;
                        }).toList() : null)
                .build();

        Resume resume = Resume.builder()
                .fileUrl(applicantRequestDto.getFileUrl())
                .skills(applicantRequestDto.getSkills())
                .build();

        resume.setApplicant(applicant);

        applicantRepository.save(applicant);

        return "Applicant and Course Added Successfully";
    }

    @Override
    public List<ApplicantResponseDto> getAllApplicants() {
        List<Applicant> applicants = applicantRepository.findAll();
        return applicants.stream().map(applicant -> ApplicantResponseDto.builder()
                .applicantName(applicant.getName())
                .applicantEmail(applicant.getEmail())
                .skills(applicant.getResume() != null ? applicant.getResume().getSkills() : null)
                .build()).toList();

    }
}
