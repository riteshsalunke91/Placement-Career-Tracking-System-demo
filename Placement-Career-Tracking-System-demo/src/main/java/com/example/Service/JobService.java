package com.example.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Model.Company;
import com.example.Model.Job;
import com.example.Repository.CompanyRepository;
import com.example.Repository.JobRepository;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;

    public JobService(JobRepository jobRepository,
                      CompanyRepository companyRepository){
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
    }

    public List<Job> getAllJobs(){
        return jobRepository.findAll();
    }

    public Job postJob(Job job, Long companyId){
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        job.setCompany(company);
        return jobRepository.save(job);
    }

    public List<Job> findJobsBySkill(String skill){
        return jobRepository.findByRequiredSkillsContaining(skill);
    }

    public void deleteJob(Long id){
        jobRepository.deleteById(id);
    }
}