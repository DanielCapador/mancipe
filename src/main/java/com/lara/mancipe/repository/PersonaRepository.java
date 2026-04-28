package com.lara.mancipe.repository;

import java.util.ArrayList;//manejo de coleccion de datos
import java.util.List;

import org.springframework.stereotype.Repository;// acceso a datos

import com.lara.mancipe.model.Persona;
//anotaciones usadas @Repository

@Repository
//indica que esta clase se maneja acceso a datos
public class PersonaRepository {

	private List<Persona> database = new ArrayList<Persona>();
	//simula una base de datos en memoria

	public PersonaRepository() {
		if (database.isEmpty()) {
			Persona obj = new Persona(Long.parseLong("111"), "Jose", 17);
			Persona obj1 = new Persona(Long.parseLong("222"), "Maria", 20);
			Persona obj2 = new Persona(Long.parseLong("333"), "David", 20);
			Persona obj3 = new Persona(Long.parseLong("444"), "Cesar", 18);
			Persona obj4 = new Persona(Long.parseLong("555"), "Carlos", 25);
			Persona obj5 = new Persona(Long.parseLong("666"), "Danna", 23);
			Persona obj6 = new Persona(Long.parseLong("777"), "Mariana", 16);
			Persona obj7 = new Persona(Long.parseLong("888"), "Valery", 24);
			Persona obj8 = new Persona(Long.parseLong("999"), "Maicol", 21);
			Persona obj9 = new Persona(Long.parseLong("1010"), "Sebastian", 19);
			database.add(obj);
			database.add(obj1);
			database.add(obj2);
			database.add(obj3);
			database.add(obj4);
			database.add(obj5);
			database.add(obj6);
			database.add(obj7);
			database.add(obj8);
			database.add(obj9);
			System.out.println("crea obj");
		}
	}

	public List<Persona> findAll() {

		return database;
	}
//retorna todos los registros
	public void save(Persona dto) {
		database.add(dto);
	}
	//guarda una persona 

	public void delete(Long id) {

		database.removeIf(p -> p.getId().equals(id));
	}
//elimina porn ID 
}