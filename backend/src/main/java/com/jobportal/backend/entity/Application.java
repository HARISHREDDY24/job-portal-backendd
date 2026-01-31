package com.jobportal.backend.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "applications")
public class Application {
    @Id
    private String id;

    @DBRef
    private Job job;

    @DBRef
    private User seeker;

    private String resumeUrl;

    private String status;
}