package com.jao.usuarios.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UsuariosService {
	
	@Autowired
	private RestTemplate restTemplate;
	
	private final String URL = "http://localhost:8081/recepcion/";
	
	public String recibirPeticion(String nombre , String tipoPeticion) {
		return restTemplate.getForObject(URL, String.class);
	}

}
