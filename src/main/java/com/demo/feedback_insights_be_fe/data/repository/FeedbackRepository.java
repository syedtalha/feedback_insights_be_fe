package com.demo.feedback_insights_be_fe.data.repository;

import com.demo.feedback_insights_be_fe.data.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
