package com.example.kafka.service;

import com.example.kafka.model.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private String message;

    @KafkaListener(topics = "topic1", groupId = "group1")
    public void consume(Course course){
        message= course + " Got the data from kafka";
        System.out.println(message);
    }

    public String getMessage() {
        return message;
    }
}
