package com.example.own_meal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class OwnMealApplication {
	public static void main(String[] args) {
		SpringApplication.run(OwnMealApplication.class, args);

	}

}
