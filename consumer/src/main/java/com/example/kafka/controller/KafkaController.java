package com.example.kafka.controller;


import com.example.kafka.model.Course;
import com.example.kafka.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService service;

    @GetMapping("/get-course")
    public ResponseEntity<String> getCourse(){
        String response=service.getMessage();
        return new ResponseEntity<String>(response, HttpStatus.OK);
    }
}