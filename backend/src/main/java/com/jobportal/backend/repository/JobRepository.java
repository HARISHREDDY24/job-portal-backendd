package com.jobportal.backend.repository;

import com.jobportal.backend.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface JobRepository extends MongoRepository<Job, String> {


    @Query("{ 'isActive': true, " +
            "$and: [ " +
            "  { $or: [ { 'title': { $regex: ?0, $options: 'i' } }, { 'skillsRequired': { $regex: ?0, $options: 'i' } } ] }, " +
            "  { 'location': { $regex: ?1, $options: 'i' } } " +
            "] }")
    Page<Job> searchJobs(String query, String location, Pageable pageable);
}