package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Persona {
	String dni;
	String nombre;
	String apellido;
	LocalDate fechaNacimiento;
	public Persona(String dni, String nombre, String apellido, LocalDate fechaNacimiento) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getDni() {
		return dni;
	}
	public String getNombre() {
		return nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}
	@Override
	public int hashCode() {
		return Objects.hash(dni);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Persona))return false;
		Persona other = (Persona) obj;
		return Objects.equals(dni, other.dni);
	}
	
	public String toString() {
		return nombre + "" + apellido + " (DNI: " + dni + ")";
		}
	
	
	
}
