package com.example.notificationservice.config;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConsumerConfig {

    @Bean
    public DefaultErrorHandler errorHandler(KafkaTemplate<String, String> kafkaTemplate) {
        // Dead-letter recoverer sends failed messages to a <topic>.DLT
        //DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(kafkaTemplate);
        // custom topic name fo rthe DLT(Dead letter topic)
        // DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(
        //     kafkaTemplate, (record, ex) -> "custom-failed-orders");
        DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(
            kafkaTemplate,
            (record, ex) ->{
                System.err.println("Failed message sent to DLT: " + record.value() + ", reason: " + ex.getMessage());
                return new org.apache.kafka.common.TopicPartition("notification-failed-orders", record.partition());
            }
        );

        // Retry 3 times with 1-second interval
        // 1000L - interval(wait 1sec between retries)
        // 3L - try 3 times before sendign thto DLT
        FixedBackOff backOff = new FixedBackOff(1000L, 3L);

        return new DefaultErrorHandler(recoverer, backOff);
    }
}