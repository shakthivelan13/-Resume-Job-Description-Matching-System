package com.example.resumeScore.repository;

import com.example.resumeScore.model.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobDescRepository extends JpaRepository<JobDescription,Integer> {
}
