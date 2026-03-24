package com.mahshoq.jpamappingsmastery.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class ApplicantRequestDto {

    private String applicantName;
    private String applicantEmail;

    private String fileUrl;
    private String skills;

    private List<ProjectRequestDto> projects;

}
