package com.jao.recepcion.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.opentelemetry.api.baggage.Baggage;

@RestController
@RequestMapping("/recepcion")
public class RecepcionController {
	private static final Logger logger = LoggerFactory.getLogger(RecepcionController.class);
	
	@Autowired
	private RestTemplate restTemplate;
	
	private final String URL = "http://localhost:8082/servicio";
	
	@GetMapping
	public String getPeticion() throws InterruptedException {
		Thread.sleep(4000);
		String nombre = Baggage.current().getEntryValue("user.name");
        String tipoPeticion = Baggage.current().getEntryValue("request.type");

        System.out.println("Recibido vía Baggage -> Nombre: " + nombre + ", Tipo: " + tipoPeticion);
        logger.info("RecepcionController::Procesando solicitud para el usuario: {} tipoPeticion: {}", nombre, tipoPeticion);
		String respuestaServicio = restTemplate.getForObject(URL, String.class);
		logger.info("RecepcionController::respuestaServicio: {}", respuestaServicio);
		return respuestaServicio;
	}

}
