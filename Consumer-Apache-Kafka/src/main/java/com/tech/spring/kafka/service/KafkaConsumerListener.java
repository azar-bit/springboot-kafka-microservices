package com.tech.spring.kafka.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tech.spring.kafka.model.Employee;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class KafkaConsumerListener {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "mixed-topic", groupId = "employee-group")
    public void listen(Object payload) {

        if (payload instanceof String) {
            System.out.println("📩 Received as String: " + payload);
            return;
        }

        if (payload instanceof Map) {
            // JSON objects are deserialized into Map by default if no type info
            Map<?, ?> map = (Map<?, ?>) payload;
            System.out.println("📩 Received as Map: " + map);

            // try to map to Employee if fields present
            try {
                Employee emp = objectMapper.convertValue(map, Employee.class);
                System.out.println("➡️ Converted to Employee: " + emp);
            } catch (Exception e) {
                System.out.println("⚠️ Could not convert map to Employee");
            }
            return;
        }

        // fallback
        System.out.println("📩 Received unknown payload type: " + payload + " (" + payload.getClass() + ")");
    }
}
