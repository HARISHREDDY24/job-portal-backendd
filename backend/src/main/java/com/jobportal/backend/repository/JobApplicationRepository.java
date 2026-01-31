package com.jobportal.backend.repository;

import com.jobportal.backend.entity.JobApplication;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JobApplicationRepository extends MongoRepository<JobApplication, String> {
}