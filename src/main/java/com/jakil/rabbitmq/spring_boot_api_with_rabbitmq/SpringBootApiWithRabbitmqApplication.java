package com.jakil.rabbitmq.spring_boot_api_with_rabbitmq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootApiWithRabbitmqApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootApiWithRabbitmqApplication.class, args);
		System.out.println("RabbitMQ Demo application using Java, Spring boot is UP!!");
	}

}
