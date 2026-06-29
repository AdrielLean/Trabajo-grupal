package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;

public class Diagnostico extends RegistroMedico{
	
	String diagnostico;
	String observaciones;
	public Diagnostico(LocalDate fecha, String descripcion, Persona profesional, String diagnostico,
			String observaciones) {
		super(fecha, descripcion, profesional);
		this.diagnostico = diagnostico;
		this.observaciones = observaciones;
	}
	
	
	
}
