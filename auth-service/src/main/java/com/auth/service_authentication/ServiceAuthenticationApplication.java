package com.auth.service_authentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class ServiceAuthenticationApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceAuthenticationApplication.class, args);
	}

}
