package com.mahshoq.jpamappingsmastery.repository;

import com.mahshoq.jpamappingsmastery.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicantRepository extends JpaRepository<Applicant,Long> {

}
