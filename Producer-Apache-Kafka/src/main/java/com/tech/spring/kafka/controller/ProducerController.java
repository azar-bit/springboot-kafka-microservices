package com.tech.spring.kafka.controller;

import com.tech.spring.kafka.model.Employee;
import com.tech.spring.kafka.service.KafkaProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/producer")
public class ProducerController {

    private final KafkaProducerService service;

    public ProducerController(KafkaProducerService service) { this.service = service; }

    @PostMapping("/sendText")
    public ResponseEntity<String> sendText(@RequestBody String message) {
        service.sendText(message);
        return ResponseEntity.ok("Text sent");
    }

    @PostMapping("/sendJson")
    public ResponseEntity<String> sendJson(@RequestBody Employee employee) {
        service.sendEmployee(employee);
        return ResponseEntity.ok("Employee sent");
    }
}
