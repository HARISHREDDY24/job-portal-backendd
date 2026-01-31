package com.jobportal.backend.service;

import com.jobportal.backend.dto.JobDto;
import com.jobportal.backend.entity.Job;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.exception.ResourceNotFoundException;
import com.jobportal.backend.repository.JobRepository;
import com.jobportal.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public Job createJob(JobDto jobDto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User employer = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Employer not found"));

        Job job = new Job();
        job.setTitle(jobDto.getTitle());
        job.setDescription(jobDto.getDescription());
        job.setCompanyName(jobDto.getCompanyName());
        job.setLocation(jobDto.getLocation());
        job.setSalary(jobDto.getSalary());
        job.setSkillsRequired(jobDto.getSkillsRequired());
        job.setEmployer(employer); // Saves the User Document reference

        return jobRepository.save(job);
    }

    @Cacheable(value = "jobs", key = "{#query, #location, #pageable.pageNumber}")
    public Page<Job> searchJobs(String query, String location, Pageable pageable) {
        return jobRepository.searchJobs(query, location, pageable);
    }

    public Job getJobById(String id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id " + id));
    }
}