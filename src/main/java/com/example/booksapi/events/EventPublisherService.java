package com.example.booksapi.events;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class EventPublisherService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper om = new ObjectMapper();

    public EventPublisherService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishFromFile(String pathToJsonFile, String topic) throws Exception {
        File file = new File(pathToJsonFile);
        List<Map<String, Object>> msgs = om.readValue(file, new TypeReference<>(){});
        String now = Instant.now().toString();
        for (Map<String, Object> m : msgs) {
            m.put("sentAt", now);
            String payload = om.writeValueAsString(m);
            kafkaTemplate.send(topic, payload);
        }
    }
}
