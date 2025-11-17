package com.demo.feedback_insights_be_fe.data;

import com.demo.feedback_insights_be_fe.data.entity.Feedback;
import com.demo.feedback_insights_be_fe.data.repository.FeedbackRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import org.slf4j.LoggerFactory;

@Component
public class DataGenerator implements CommandLineRunner {

    private final FeedbackRepository feedbackRepository;

    public DataGenerator(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public void run(String... args) {
        var log = LoggerFactory.getLogger(DataGenerator.class);
        if (feedbackRepository.count() == 0) {
            log.info("No feedback found. Generating sample data...");
            var f1 = new Feedback("The app is too slow and crashes often on my Android device. It's frustrating to use.");
            var f2 = new Feedback("I love the new dark mode feature, it's so easy on the eyes! Great job on the UI update.");
            var f3 = new Feedback("Customer support was unhelpful and I couldn't find the settings page. The navigation is confusing.");
            var f4 = new Feedback("The checkout process is seamless and very fast. Much better than your competitor's app.");
            var f5 = new Feedback("Why can't I export my data to a CSV file? This is a basic feature that should be included.");
            feedbackRepository.saveAll(List.of(f1, f2, f3, f4, f5));
            log.info("... generated {} sample feedback entries.", feedbackRepository.count());
        }
    }
}
