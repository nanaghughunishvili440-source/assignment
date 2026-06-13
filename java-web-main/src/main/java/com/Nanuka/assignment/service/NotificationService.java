package com.Nanuka.assignment.service;

import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    @Async
    public CompletableFuture<String> sendSubmissionNotification(String username) {
        logger.info("Sending async submission notification for {}", username);
        return CompletableFuture.completedFuture("Notification sent to " + username);
    }
}
