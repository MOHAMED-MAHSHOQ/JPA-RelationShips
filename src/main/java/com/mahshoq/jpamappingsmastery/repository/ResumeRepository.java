package com.mahshoq.jpamappingsmastery.repository;

import com.mahshoq.jpamappingsmastery.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumeRepository extends JpaRepository<Resume,Long> {
}
