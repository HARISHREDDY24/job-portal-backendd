package com.jobportal.backend.service;

import com.jobportal.backend.entity.Application;
import com.jobportal.backend.entity.Job;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.repository.ApplicationRepository;
import com.jobportal.backend.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final FileStorageService fileStorageService;

    // REMOVED: private final KafkaTemplate<String, String> kafkaTemplate;

    public Application applyJob(String jobId, User seeker, MultipartFile resume) throws IOException {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        String resumeUrl = fileStorageService.storeFile(resume);

        Application application = new Application();
        application.setJob(job);
        application.setSeeker(seeker);
        application.setResumeUrl(resumeUrl);
        application.setStatus("APPLIED");

        Application savedApplication = applicationRepository.save(application);

        // String message = "New application for job: " + job.getTitle() + " by " + seeker.getName();
        // kafkaTemplate.send("job-applications", message);

        return savedApplication;
    }

    public List<Application> getApplicationsByJob(String jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    public List<Application> getMyApplications(String email) {
        return applicationRepository.findBySeekerEmail(email);
    }
}