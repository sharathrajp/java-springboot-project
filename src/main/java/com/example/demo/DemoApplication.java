package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import java.util.Arrays;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
    CommandLineRunner logStartup(Environment environment) {
		return args -> {
			System.out.println("Application started successfully.");
			System.out.println("Active profiles: " + Arrays.toString(environment.getActiveProfiles()));
			System.out.println("Server port: " + environment.getProperty("server.port"));
		};
	}
}
