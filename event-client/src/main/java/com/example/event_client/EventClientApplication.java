package com.example.event_client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@SpringBootApplication
public class EventClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventClientApplication.class, args);
	}

}

@Component
class GreetingListener {
	@EventListener
	void onGreetingReceieved(GreetingReceieved event) {
		System.out.println("Greeting received: " + event.message());
	}
}

@RestController
class GreetingController {

	private final ApplicationEventPublisher publisher;

	public GreetingController(ApplicationEventPublisher publisher) {
		this.publisher = publisher;
	}

	@PostMapping("/greetings")
	public String fetchGreeting() {
		String greeting = RestClient.create()
				.get()
				.uri("http://localhost:8080/api/hello")
				.retrieve()
				.body(String.class);
		publisher.publishEvent(new GreetingReceieved(greeting));
		return greeting;
	}

}

record GreetingReceieved(String message) {
}
