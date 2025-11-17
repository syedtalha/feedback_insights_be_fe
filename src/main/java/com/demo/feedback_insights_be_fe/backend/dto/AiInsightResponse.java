package com.demo.feedback_insights_be_fe.backend.dto;

import java.util.List;

public record AiInsightResponse(String sentiment, List<String> topics, String actionableInsight) {
}
