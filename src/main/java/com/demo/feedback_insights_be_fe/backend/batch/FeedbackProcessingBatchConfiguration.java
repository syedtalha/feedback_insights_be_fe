package com.demo.feedback_insights_be_fe.backend.batch;

import com.demo.feedback_insights_be_fe.backend.dto.AiInsightResponse;
import com.demo.feedback_insights_be_fe.backend.service.InsightGenerationService;
import com.demo.feedback_insights_be_fe.data.entity.Feedback;
import com.demo.feedback_insights_be_fe.data.entity.Insight;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import jakarta.persistence.EntityManagerFactory;

@Configuration
public class FeedbackProcessingBatchConfiguration {

    private final InsightGenerationService insightGenerationService;
    private final EntityManagerFactory entityManagerFactory;

    public FeedbackProcessingBatchConfiguration(InsightGenerationService insightGenerationService, EntityManagerFactory entityManagerFactory) {
        this.insightGenerationService = insightGenerationService;
        this.entityManagerFactory = entityManagerFactory;
    }

    @Bean
    public JpaPagingItemReader<Feedback> reader() {
        return new JpaPagingItemReaderBuilder<Feedback>()
                .name("feedbackReader")
                .entityManagerFactory(entityManagerFactory)
                .queryString("select f from Feedback f where f.processed = false")
                .pageSize(10)
                .build();
    }

    @Bean
    public ItemProcessor<Feedback, Insight> processor() {
        return feedback -> {
            AiInsightResponse response = insightGenerationService.generateInsight(feedback.getText());
            Insight insight = new Insight();
            insight.setFeedback(feedback);
            insight.setSentiment(response.sentiment());
            insight.setTopics(response.topics());
            insight.setActionableInsight(response.actionableInsight());
            feedback.setProcessed(true);
            return insight;
        };
    }

    @Bean
    public JpaItemWriter<Insight> writer() {
        JpaItemWriter<Insight> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(entityManagerFactory);
        return writer;
    }

    @Bean
    public Step feedbackProcessingStep(JobRepository jobRepository, PlatformTransactionManager transactionManager,
                                     JpaPagingItemReader<Feedback> reader, ItemProcessor<Feedback, Insight> processor,
                                     JpaItemWriter<Insight> writer) {
        return new StepBuilder("feedbackProcessingStep", jobRepository)
                .<Feedback, Insight>chunk(10, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job feedbackProcessingJob(JobRepository jobRepository, Step feedbackProcessingStep) {
        return new JobBuilder("feedbackProcessingJob", jobRepository)
                .flow(feedbackProcessingStep)
                .end()
                .build();
    }
}
