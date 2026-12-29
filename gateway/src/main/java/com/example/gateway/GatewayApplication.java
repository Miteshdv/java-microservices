package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.stripPrefix;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

@SpringBootApplication
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

	@Bean
	RouterFunction<ServerResponse> apiGW() {
		var api = route("api")
				.GET("/api/**", http())
				.before(stripPrefix(1))
				.filter(lb("service"))
				.build();
		var greetings = route("event-client")
				.POST("/greetings", http())
				.filter(lb("event-client"))
				.build();

		var kafka = route("kafka-client")
				.POST("/kafka/**", http())
				.filter(lb("kafka-client"))
				.build();

		var frontend = route("frontend")
				.GET("/**", http())
				.before(uri("http://127.0.0.1:8020"))
				.build();

		return api.and(greetings).and(kafka).and(frontend);
	}

}
