package com.lara.mancipe.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;// marca clase como logica de negocio

import com.lara.mancipe.model.Persona;
import com.lara.mancipe.repository.PersonaRepository;

@Service
//Indica que esta clase contiene la lógica del negocio

public class PersonaService {
	
	private final PersonaRepository repo = new PersonaRepository();
	// Instancia del repositorio (manejo de datos)

	public List<Persona> obtenerTodas(){
		return repo.findAll();
	}
	// Retorna todas las personas

	public void guardar(Persona dto) {
		repo.save(dto);
	}
	// Guarda una persona

	public Persona buscarPorId(long id) {
		return repo.findAll()
			.stream()
			.filter(p->p.getId().equals(id))
			.findFirst()
			.orElse(null);
	}
	// Busca una persona por ID

	public boolean actualizar(Long id, Persona mod) {
		Persona existe = buscarPorId(id);
		if(existe != null) {
			existe.setId(mod.getId());
			existe.setEdad(mod.getEdad());
			existe.setNombre(mod.getNombre());
			return true;
		}
		return false;
	}
	// Actualiza datos de una persona

	public boolean eleminar(Long id) {
		if(buscarPorId(id) != null) {
			repo.delete(id);
			return true;
		}
		return false;
	}
	// Elimina una persona
}