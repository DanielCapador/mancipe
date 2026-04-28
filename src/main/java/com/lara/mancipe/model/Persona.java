package com.lara.mancipe.model;

import java.io.Serializable;// permite convertir objetos en bytes(serializacion)
import java.util.Objects;//ayuda en equals() y hashCode()
//anotaciones usadas: @Override

public class Persona implements Serializable {

	private static final long serialVersionUID = -6993169851499031096L;
	private Long id;//se uso para registrar persona 
	private String nombre; //se uso para registrar persona 
	private int edad; //se uso para registrar persona 
	
	public Persona() {
		super();
	}

	public Persona(Long id, String nombre, int edad) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	@Override  //genra codigo hash
	public int hashCode() {
		return Objects.hash(edad, id, nombre);
	}

	@Override// compara objetos 
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return edad == other.edad && Objects.equals(id, other.id) && Objects.equals(nombre, other.nombre);
	}

	@Override // representacion en texto
	public String toString() {
		return "Persona [id=" + id + ", nombre=" + nombre + ", edad=" + edad + "]";
	}

	
	
}