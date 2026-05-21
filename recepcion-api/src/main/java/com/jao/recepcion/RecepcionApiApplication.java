package com.jao.recepcion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class RecepcionApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(RecepcionApiApplication.class, args);
	}
	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder builder) {
	    // Al usar el builder, Spring inyecta automáticamente los 
	    // interceptores de OpenTelemetry en el objeto RestTemplate.
	    return builder.build();
	}


}
