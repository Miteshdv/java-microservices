package com.example.kafka_client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.concurrent.CompletableFuture;

@SpringBootApplication
public class KafkaClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaClientApplication.class, args);
	}

}

@RestController
class KafkaGreetingController {
	private final KafkaTemplate<String, String> kafkaTemplate;

	public KafkaGreetingController(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	@PostMapping(value = "/kafka/greetings", consumes = "text/plain")
	CompletableFuture<ResponseEntity<Void>> sendKafkaTopic(@RequestBody String message) {
		return this.kafkaTemplate.send("greetings", message).thenApply(result -> ResponseEntity.accepted().build());
	}

}
