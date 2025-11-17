package com.demo.feedback_insights_be_fe.data.repository;

import com.demo.feedback_insights_be_fe.data.entity.Insight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsightRepository extends JpaRepository<Insight, Long> {
}
