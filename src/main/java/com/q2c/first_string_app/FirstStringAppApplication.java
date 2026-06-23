package com.q2c.first_string_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
@Profile("dev")
@Configuration
public class FirstStringAppApplication {
	public static void main(String[] args) {
		SpringApplication.run(FirstStringAppApplication.class, args);
	}
}
