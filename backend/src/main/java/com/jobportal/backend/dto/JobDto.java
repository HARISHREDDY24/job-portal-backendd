package com.jobportal.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobDto {
    private String title;
    private String description;
    private String companyName;
    private String location;
    private Double salary;
    private String skillsRequired;
}