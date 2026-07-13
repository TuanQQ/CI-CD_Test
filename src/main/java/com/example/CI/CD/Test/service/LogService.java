package com.example.CI.CD.Test.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Slf4j
@Service
public class LogService {
    @Scheduled(fixedRate = 5000)
    public void printLog() {
        log.info("Application is running... {}", LocalDateTime.now());
    }
}
