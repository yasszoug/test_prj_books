package com.example.booksapi.kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventConsumer {

    @KafkaListener(topics = "my-topic", groupId = "book-api-consumers")
    public void consume(ConsumerRecord<String, String> record) {
        System.out.println("[CONSOMMÉ] Topic=" + record.topic() +
                " | Partition=" + record.partition() +
                " | Offset=" + record.offset() +
                " | Message=" + record.value());
    }
}
