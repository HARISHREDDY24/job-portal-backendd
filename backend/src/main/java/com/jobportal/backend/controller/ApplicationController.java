package com.jobportal.backend.controller;

import com.jobportal.backend.entity.User;
import com.jobportal.backend.service.ApplicationService;
import com.jobportal.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;
    private final UserService userService;

    @PostMapping(value = "/{jobId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('JOB_SEEKER')")
    public ResponseEntity<String> applyForJob(
            @PathVariable String jobId, // CHANGED: MongoDB uses String IDs
            @RequestParam("resume") MultipartFile resume,
            Authentication authentication) throws IOException {

        User seeker = userService.getUserByEmail(authentication.getName());

        applicationService.applyJob(jobId, seeker, resume);

        return ResponseEntity.ok("Application submitted successfully!");
    }
}