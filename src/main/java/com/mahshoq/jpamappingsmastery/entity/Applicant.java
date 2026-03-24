package com.mahshoq.jpamappingsmastery.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "applicants")
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private String email;

    @OneToOne(mappedBy = "applicant",cascade = CascadeType.PERSIST)
    private Resume resume;

    @OneToMany(mappedBy = "applicant",cascade = CascadeType.ALL,orphanRemoval = true)
    @Builder.Default
    private List<Project> projects = new ArrayList<>();
}
