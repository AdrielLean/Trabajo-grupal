package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;

public class Enfermero extends Persona{
	String sector;

	public Enfermero(String dni, String nombre, String apellido, LocalDate fechaNacimiento, String sector) {
		super(dni, nombre, apellido, fechaNacimiento);
		this.sector = sector;
	}

	public String getSector() {
		return sector;
	}
	
	
	
}
