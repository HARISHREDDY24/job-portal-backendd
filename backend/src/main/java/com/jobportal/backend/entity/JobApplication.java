package com.jobportal.backend.entity;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "applications")
public class JobApplication {
    @Id
    private String id;

    @DBRef
    private Job job;

    @DBRef
    private User jobSeeker;

    private String resumeUrl;
    private ApplicationStatus status = ApplicationStatus.APPLIED;

    @CreatedDate
    private LocalDateTime appliedAt;
}