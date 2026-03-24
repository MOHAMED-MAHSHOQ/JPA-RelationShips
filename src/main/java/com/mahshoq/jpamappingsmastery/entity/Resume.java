package com.mahshoq.jpamappingsmastery.entity;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "resumes")
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String fileUrl;

    private String skills;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "applicant_id",referencedColumnName = "id")
    private Applicant applicant;

    public void setApplicant(Applicant applicant) {
        this.applicant = applicant;

        if (applicant.getResume() != this) {
            applicant.setResume(this);
        }
    }

}























/**
 * HOW THIS BIDIRECTIONAL SAVE WORKS (OWNER SIDE):
 * * 1. RECEPTION: The Controller receives the JSON POST request. Jackson maps
 * the JSON payload into our ResumeRequestDTO using the DTO's setter methods.
 * 2. EXTRACTION: The Service layer extracts the data and creates empty
 * Resume and Applicant entity objects in memory.
 * 3. THE SMART SETTER (SYNC): We call `resume.setApplicant(applicant)`.
 * Because we added custom logic inside this setter in Resume.java, it does TWO things:
 * a) The Resume grabs the Applicant.
 * b) It forces the Applicant to grab the Resume back (`applicant.setResume(this)`).
 * They are now perfectly linked in a two-way street in Java memory.
 * 4. THE TRIGGER: We call `resumeRepository.save(resume)`.
 * 5. THE CASCADE: Hibernate pauses saving the Resume because it needs the `applicant_id`.
 * Because `Resume` has CascadeType.ALL, Hibernate goes to the database, saves
 * the Applicant first, gets the new ID from Postgres, and writes that ID
 * onto the Applicant object sitting in our memory.
 * 6. THE FINAL LINK: Hibernate resumes saving the Resume. It looks at the linked
 * Applicant in memory, grabs that brand new ID, and uses it to fill in the
 * `applicant_id` foreign key column in the database.
 */