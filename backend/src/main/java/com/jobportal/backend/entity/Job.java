package com.jobportal.backend.entity;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "jobs")
public class Job {
    @Id
    private String id; // CHANGED to String

    private String title;
    private String description;
    private String companyName;
    private String location;
    private Double salary;
    private String skillsRequired;

    @DBRef
    private User employer;

    @CreatedDate
    private LocalDateTime postedAt;

    private boolean isActive = true;
}