package com.example.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Model.Job;

@Repository
public interface JobRepository 
        extends JpaRepository<Job, Long> {

    List<Job> findByRequiredSkillsContaining(String skill);
}