package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;

public class Medico extends Persona{
	String especialidad;

	public Medico(String dni, String nombre, String apellido, LocalDate fechaNacimiento, String especialidad) {
		super(dni, nombre, apellido, fechaNacimiento);
		this.especialidad = especialidad;
	}

	public String getEspecialidad() {
		return especialidad;
	}
	
	
	
}
