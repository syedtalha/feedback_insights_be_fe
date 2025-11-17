package com.demo.feedback_insights_be_fe.backend.controller;

import com.demo.feedback_insights_be_fe.data.entity.Insight;
import com.demo.feedback_insights_be_fe.data.repository.FeedbackRepository;
import com.demo.feedback_insights_be_fe.data.repository.InsightRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final FeedbackRepository feedbackRepository;
    private final InsightRepository insightRepository;
    private final JobLauncher jobLauncher;
    private final Job job;

    public DashboardController(FeedbackRepository feedbackRepository, InsightRepository insightRepository, JobLauncher jobLauncher, Job job) {
        this.feedbackRepository = feedbackRepository;
        this.insightRepository = insightRepository;
        this.jobLauncher = jobLauncher;
        this.job = job;
    }

    @GetMapping("/metrics")
    public Map<String, Object> getMetrics() {
        long totalFeedback = feedbackRepository.count();
        List<Insight> insights = insightRepository.findAll();
        Map<String, Long> sentimentCounts = insights.stream()
                .collect(Collectors.groupingBy(Insight::getSentiment, Collectors.counting()));
        Map<String, Long> topicCounts = insights.stream()
                .flatMap(insight -> insight.getTopics().stream())
                .collect(Collectors.groupingBy(topic -> topic, Collectors.counting()));

        return Map.of(
                "totalFeedback", totalFeedback,
                "sentimentCounts", sentimentCounts,
                "topicCounts", topicCounts
        );
    }

    @GetMapping("/insights")
    public Page<Insight> getInsights() {
        return insightRepository.findAll(PageRequest.of(0, 20));
    }

    @GetMapping("/trigger-job")
    public String triggerJob() throws Exception {
        JobParameters params = new JobParametersBuilder()
                .addString("JobID", String.valueOf(System.currentTimeMillis()))
                .toJobParameters();
        jobLauncher.run(job, params);
        return "Batch job triggered successfully!";
    }
}
