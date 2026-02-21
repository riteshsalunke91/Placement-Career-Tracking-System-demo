package com.example.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Model.Job;
import com.example.Repository.JobRepository;

@Service
public class RecommendationService {

    private final JobRepository jobRepository;

    public RecommendationService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<Job> recommendJobs(String studentSkills) {
        return jobRepository.findByRequiredSkillsContaining(studentSkills);
    }
}
