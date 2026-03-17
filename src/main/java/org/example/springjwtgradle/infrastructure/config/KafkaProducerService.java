package org.example.springjwtgradle.infrastructure.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.example.springjwtgradle.user.application.dto.AuthEventMessage;
import org.example.springjwtgradle.user.application.dto.UserResponse;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendAuthResponse(AuthEventMessage authEventMessage) {
        try {
            String json = new ObjectMapper().writeValueAsString(authEventMessage.getMessage());
            kafkaTemplate.send("auth-event-topic", json);
            System.out.println("Auth event message sent to topic: " + json);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
