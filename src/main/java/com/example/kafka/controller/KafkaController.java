package com.example.kafka.controller;

import com.example.kafka.config.KafkaConfig;
import com.example.kafka.dto.Demo;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class KafkaController {

    private final KafkaTemplate<String, Object> kafkaTemplate;


    public KafkaController(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @GetMapping
    public String hello() {
        kafkaTemplate.send(KafkaConfig.topicName,"1", new Demo(1, "Demo"))
                .whenComplete((res, err) -> {
                    if(err == null){
                        System.out.println("Published event!!!!");
                    }
        });
        return "Done";
    }
}
