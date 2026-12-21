package com.matrimony;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MatrimonyBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(MatrimonyBackendApplication.class, args);
	}

}
