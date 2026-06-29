package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Paciente extends Persona {
	
	List<RegistroMedico> historial;
	Set<String> alergias;
	boolean tieneObraSocial;
	public Paciente(String dni, String nombre, String apellido, LocalDate fechaNacimiento, boolean tieneObraSocial) {
		super(dni, nombre, apellido, fechaNacimiento);
		this.historial = new ArrayList<>();
		this.alergias = new HashSet<>();
		this.tieneObraSocial = tieneObraSocial;
	}
	public List<RegistroMedico> getHistorial() {
		return historial;
	}
	public Set<String> getAlergias() {
		return alergias;
	}
	public boolean isTieneObraSocial() {
		return tieneObraSocial;
	}
	public void agregarRegistro(RegistroMedico registro) {
	    this.historial.add(registro);
	}
	
	
	
}
