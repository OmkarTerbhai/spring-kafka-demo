package com.example.kafka.config;

import com.example.kafka.dto.Demo;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer {

    @KafkaListener(
            topics = KafkaConfig.topicName,
            groupId = "group-1",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void listen(Demo message) {
        System.out.println("Consumed event!!!");
        System.out.println(message);
    }
}
