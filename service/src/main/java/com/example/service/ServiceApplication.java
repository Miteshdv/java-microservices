package com.example.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class ServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceApplication.class, args);
	}

}

@RestController
class HelloController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello, World!";
	}
}

@Component
class KafkaGreetingsListener {
	@KafkaListener(topics = "greetings", groupId = "greetings-service")
	void receievGreetings(String message) {
		System.out.println("Received greeting: " + message);
	}
}
