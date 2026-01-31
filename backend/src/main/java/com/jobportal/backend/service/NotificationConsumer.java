package com.jobportal.backend.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationConsumer {

    @KafkaListener(topics = "job-applications", groupId = "job-portal-group")
    public void consume(String message) {
        log.info("Received Kafka Message: {}", message);
    }
}