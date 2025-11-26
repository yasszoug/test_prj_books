package com.example.booksapi.kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
public class EventKafkaTest {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private static BlockingQueue<ConsumerRecord<String, String>> records = new LinkedBlockingQueue<>();

    @KafkaListener(topics = "test-topic", groupId = "test-group")
    public void listen(ConsumerRecord<String, String> record) {
        records.add(record);
    }

    @Test
    void testKafkaMessageIsConsumed() throws Exception {
        String payload = "{ \"id\": 999, \"message\": \"test\" }";

        kafkaTemplate.send("test-topic", payload);

        ConsumerRecord<String, String> record = records.poll(5, java.util.concurrent.TimeUnit.SECONDS);

        assertThat(record).isNotNull();
        assertThat(record.value()).contains("test");
    }
}
