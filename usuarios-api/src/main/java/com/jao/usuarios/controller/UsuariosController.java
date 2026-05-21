package com.jao.usuarios.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jao.usuarios.service.UsuariosService;

import io.opentelemetry.api.baggage.Baggage;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.Scope;

@RestController
@RequestMapping("/usuarios")
public class UsuariosController {

    private static final Logger logger = LoggerFactory.getLogger(UsuariosController.class);

    @Autowired
    private UsuariosService usersService;

    // El Tracer se encarga de crear Spans personalizados
    @Autowired
    private Tracer tracer;

    @GetMapping("/{nombre}")
    
    public String getUsuarioPeticion(@PathVariable String nombre, 
            @RequestParam(defaultValue = "standard") String tipoPeticion) {
    	logger.info("UsuariosController::INI");
    	Baggage baggage = Baggage.builder()
                .put("user.name", nombre)
                .put("request.type", tipoPeticion)
                .build();
        // -------------------------------

        Span span = tracer.spanBuilder("getUserAge-controller").startSpan();
        
        // Tienes que envolver la llamada en AMBOS scopes: el del Span y el del Baggage
        try (Scope spanScope = span.makeCurrent();
             Scope baggageScope = baggage.makeCurrent()) { // <--- MUY IMPORTANTE

            span.setAttribute("user.name", nombre);
            span.setAttribute("request.type", tipoPeticion);

            logger.info("UsuariosController::Procesando solicitud...");
            
            // Ahora, al estar dentro del baggageScope, el RestTemplate 
            // inyectará los datos en las cabeceras HTTP automáticamente.
            return usersService.recibirPeticion(nombre, tipoPeticion);

        } catch (Exception e) {
            span.recordException(e);
            throw e;
        } finally {
            span.end();
        }
    }
}