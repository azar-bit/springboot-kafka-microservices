package com.tech.spring.kafka.service;


 import com.tech.spring.kafka.model.Employee;
 import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String TOPIC = "mixed-topic";

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendText(String text) {
        kafkaTemplate.send(TOPIC, text);
        System.out.println("✅ Sent text: " + text);
    }

    public void sendEmployee(Employee employee) {
        kafkaTemplate.send(TOPIC, employee);
        System.out.println("✅ Sent employee: " + employee);
    }
}
