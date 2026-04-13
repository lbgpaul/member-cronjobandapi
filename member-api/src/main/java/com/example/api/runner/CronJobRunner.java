package com.example.api.runner;

import com.example.api.service.MemberReportService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class CronJobRunner implements CommandLineRunner {

    private final MemberReportService reportService;
    private final ApplicationContext ctx;

    public CronJobRunner(MemberReportService reportService, ApplicationContext ctx) {
        this.reportService = reportService;
        this.ctx = ctx;
    }

    @Override
    public void run(String... args) throws Exception {
        if (Arrays.asList(args).contains("--run-cronjob")) {
            reportService.generateDailyReport();
            // Terminate Spring Boot gracefully
            int exitCode = SpringApplication.exit(ctx, () -> 0);
            System.exit(exitCode);
        }
    }
}
