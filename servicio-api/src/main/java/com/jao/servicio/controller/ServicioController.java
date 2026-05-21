package com.jao.servicio.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.opentelemetry.api.baggage.Baggage;

@RestController
@RequestMapping("/servicio")
public class ServicioController {
	private static final Logger logger = LoggerFactory.getLogger(ServicioController.class);
	
	@GetMapping
	public String getServicio() {
		try {
			logger.info("ServicioController::INI");
			Thread.sleep(500);
			String nombre = Optional.ofNullable(Baggage.current().getEntryValue("user.name")).orElse("Invitado");
		    String tipo = Optional.ofNullable(Baggage.current().getEntryValue("request.type")).orElse("none");
		    
		    if (nombre == null) nombre = "Invitado";
		    if (tipo == null) tipo = "none";

		    String momentoDay;

		    // 2. Switch estándar de Java 11
		    switch (tipo.toLowerCase()) {
		        case "desayuno":
		        case "mañana":
		            momentoDay = "un café fuerte";
		            break;
		        case "comida":
		        case "mediodía":
		            momentoDay = "un menú del día";
		            break;
		        case "merienda":
		        case "tarde":
		            momentoDay = "un chocolate con churros";
		            break;
		        case "cena":
		        case "noche":
		            momentoDay = "una sopa ligera";
		            break;
		        default:
		            momentoDay = "un vaso de agua";
		            break;
		    }

		  
		    // Log para verificar la trazabilidad
		    logger.info("ServicioController::PROCESO FINAL: Usuario [{}] solicitó [{}] -> Resultado: {}", nombre, tipo, momentoDay);

		    return "Servicio completado para " + nombre + ": " + momentoDay;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "OK";
	}
	
}
