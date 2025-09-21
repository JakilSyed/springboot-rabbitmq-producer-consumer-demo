package com.jakil.rabbitmq.spring_boot_api_with_rabbitmq.service;

import com.jakil.rabbitmq.spring_boot_api_with_rabbitmq.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonConsumer {
    private static final Logger log = LoggerFactory.getLogger(RabbitMQJsonConsumer.class);

    @RabbitListener(queues = {"${rabbitmq.queue.json.name}"})
    public void consumeJsonMessage(User user) {
        log.info("Inside RabbitMQJsonConsumer::consumeJsonMessage");
        log.info(String.format("Received json message -> %s", user.toString()));
    }

}
