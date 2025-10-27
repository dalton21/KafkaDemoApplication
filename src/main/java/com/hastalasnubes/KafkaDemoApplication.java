package com.hastalasnubes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


@SpringBootApplication
@RestController
@RequestMapping("/api/messages")
public class KafkaDemoApplication {


    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;


    private static final String TOPIC = "demo_topic";


    public static void main(String[] args) {
        SpringApplication.run(KafkaDemoApplication.class, args);
    }


    // --- PRODUCER ---
    @PostMapping
    public String sendMessage(@RequestParam String message) {
        kafkaTemplate.send(TOPIC, message);
        return "Mensaje enviado a Kafka: " + message;
    }


    // --- CONSUMER ---
    @KafkaListener(topics = TOPIC, groupId = "demo-group")
    public void listen(String message) {
        System.out.println("Mensaje recibido desde Kafka: " + message);
    }
}