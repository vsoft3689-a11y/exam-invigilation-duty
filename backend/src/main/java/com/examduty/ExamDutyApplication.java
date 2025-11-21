package com.examduty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ExamDutyApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExamDutyApplication.class, args);
    }
}

