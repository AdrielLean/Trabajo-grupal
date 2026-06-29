package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;

public abstract class RegistroMedico  {

	LocalDate fecha;
	String descripcion;
	Persona profesional;
	public RegistroMedico(LocalDate fecha, String descripcion, Persona profesional) {
		this.fecha = fecha;
		this.descripcion = descripcion;
		this.profesional = profesional;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Persona getProfesional() {
		return profesional;
	}
	public void setProfesional(Persona profesional) {
		this.profesional = profesional;
	}
	
	
	
}
