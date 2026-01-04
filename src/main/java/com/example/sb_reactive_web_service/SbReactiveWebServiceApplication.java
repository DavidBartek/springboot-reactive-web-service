package com.example.sb_reactive_web_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SbReactiveWebServiceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SbReactiveWebServiceApplication.class, args);
		GreetingClient greetingClient = context.getBean(GreetingClient.class);

		// block for the content here; if not, JVM might exit before message is logged
		// blocking does defeat the purpose of reactive programming; pattern is used to demonstrate example
		System.out.println(">> message = " + greetingClient.getMessage().block());
	}

}
