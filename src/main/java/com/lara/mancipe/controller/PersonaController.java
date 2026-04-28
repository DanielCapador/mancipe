package com.lara.mancipe.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*; //permite usar @GetMapping @PostMapping @PutMapping @DeleteMapping @RequestBody


import com.lara.mancipe.model.Persona;
import com.lara.mancipe.service.PersonaService;

@RestController 
//Indica que la clase es un controlador REST (responde con JSON)

@RequestMapping("/persona") 
//Define la ruta base de la API

public class PersonaController {

	private final PersonaService service;
	// Servicio que contiene la lógica del negocio

	public PersonaController(PersonaService service) {
		this.service = service;
	}
	// Constructor para inyección de dependencias

	@GetMapping
	// Maneja peticiones GET para listar todas las personas
	public List<Persona> getPersonas(){
		return service.obtenerTodas();
	}

	@GetMapping("/{id}")
	// Obtiene una persona por su ID desde la URL
	public Persona getPersona(@PathVariable Long id){
		return service.buscarPorId(id);
	}

	@PostMapping
	// Recibe un JSON y lo convierte en objeto Persona
	public String postPersona(@RequestBody Persona p) {
		service.guardar(p);
		return "Creado";
	}

	@PutMapping("/{id}")
	// Actualiza una persona existente usando su ID
	public String putPersona(@PathVariable Long id, @RequestBody Persona p) {
		return service.actualizar(id, p)? 
			"Se actualizo Correctamente" : 
			"No se encontro la Persona";
	}

	@DeleteMapping("/{id}")
	// Elimina una persona por su ID
	public String deletePersona(@PathVariable Long id) {
		if(service.eleminar(id)) {
			return "Se elimino correctamente";
		}
		return "No se encontro la Persona";
	}
}