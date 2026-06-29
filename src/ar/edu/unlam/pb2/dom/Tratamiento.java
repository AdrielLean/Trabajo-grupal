package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;

public class Tratamiento extends RegistroMedico{
	
	Integer duracionDias;
	public Tratamiento(LocalDate fecha, String descripcion, Persona profesional,
			Integer duracionDias) {
		super(fecha, descripcion, profesional);
		this.duracionDias = duracionDias;
	}
	
	
	
}
