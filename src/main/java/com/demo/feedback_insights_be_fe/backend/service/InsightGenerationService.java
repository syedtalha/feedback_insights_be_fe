package com.demo.feedback_insights_be_fe.backend.service;

import com.demo.feedback_insights_be_fe.backend.dto.AiInsightResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class InsightGenerationService {

    private final ChatClient chatClient;

    public InsightGenerationService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public AiInsightResponse generateInsight(String feedbackText) {
        return chatClient.prompt()
                .system("""
                        You are a feedback analysis expert. Analyze the user's feedback and return a JSON object with three keys:
                        - "sentiment": "POSITIVE", "NEGATIVE", or "NEUTRAL"
                        - "topics": a list of 1-3 keywords
                        - "actionableInsight": a 1-2 sentence summary for business action
                        """)
                .user(feedbackText)
                .call()
                .entity(AiInsightResponse.class);
    }
}
