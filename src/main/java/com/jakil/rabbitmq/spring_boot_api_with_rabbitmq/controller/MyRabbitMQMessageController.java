package com.jakil.rabbitmq.spring_boot_api_with_rabbitmq.controller;

import com.jakil.rabbitmq.spring_boot_api_with_rabbitmq.dto.User;
import com.jakil.rabbitmq.spring_boot_api_with_rabbitmq.service.RabbitMQJsonProducer;
import com.jakil.rabbitmq.spring_boot_api_with_rabbitmq.service.RabbitMQProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/spring-rabbitMQ-application/v1")
public class MyRabbitMQMessageController {
    private RabbitMQProducer rabbitMQProducer;

    private RabbitMQJsonProducer rabbitMQJsonProducer;

    public MyRabbitMQMessageController(RabbitMQProducer rabbitMQProducer, RabbitMQJsonProducer rabbitMQJsonProducer) {
        this.rabbitMQProducer = rabbitMQProducer;
        this.rabbitMQJsonProducer = rabbitMQJsonProducer;
    }


    @GetMapping("/publish")
    public ResponseEntity<String> sendMessage(@RequestParam("message") String message) {
        rabbitMQProducer.sendMessage(message);
        return ResponseEntity.ok("Message sent to RabbitMQ.");
    }


    @PostMapping("/publish")
    public ResponseEntity<String> sendJsonMessage(@RequestBody User user) {
        rabbitMQJsonProducer.sendJsonMessage(user);
        return ResponseEntity.ok("Json message sent to RabbitMQ.");
    }
}