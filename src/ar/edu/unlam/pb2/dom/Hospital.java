package ar.edu.unlam.pb2.dom;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Hospital {
	
	HashSet<Paciente> pacientes;
	HashSet<Persona> personal;
	HashMap<Integer, Habitacion> habitaciones;
	HashMap<String, Medicamento> medicamentos;
	List<Internacion> internaciones;
	List<RegistroMedico> historialMedico;
	List<AplicacionMedicamento> aplicacionesMedicamento;
	
	public Hospital() {
	    this.pacientes = new HashSet<>();
	    this.personal = new HashSet<>();
	    this.habitaciones = new HashMap<>();
	    this.medicamentos = new HashMap<>();
	    this.internaciones = new ArrayList<>();
	    this.historialMedico = new ArrayList<>();
	    this.aplicacionesMedicamento = new ArrayList<>();
	}
	public void registrarPaciente(Paciente paciente) throws Exception{
		
		if(this.pacientes.contains(paciente)) {
			throw new PacienteDuplicado("Paciente Duplicado");
		}
		
		this.pacientes.add(paciente);
		
	}
	public void registrarPersonal(Persona personal) {
		
		this.personal.add(personal);
		
	}
	
	public void agregarHabitacion(Habitacion habitacion) {
		
		this.habitaciones.put(habitacion.numero, habitacion);
		
	}
	
	public void internarPaciente(String dni, int numeroHabitacion) throws Exception {
		
		Paciente paciente = buscarPaciente(dni);
		Habitacion habitacion = this.habitaciones.get(numeroHabitacion);
		
		for (Internacion i : internaciones) {
		    if (i.getPaciente().equals(paciente) &&
		        i.getEstado() == EstadoInternacion.ACTIVA) {
		        throw new PacienteYaInternado("El paciente ya esta internado");
		    }
		}
		
		if(habitacion == null) {
			throw new HabitacionNoEncontrada("Habitacion no encontrada en el sistema");
		}
		
		Cama cama = obtenerCamaDisponible(numeroHabitacion);
		
		cama.setOcupada(true);
		
		Internacion internacion = new Internacion(paciente, cama);
		
		this.internaciones.add(internacion);
		
	}
	public Cama obtenerCamaDisponible(int numeroHabitacion) throws Exception {
		
		Habitacion habitacion = this.habitaciones.get(numeroHabitacion);
		
		if(habitacion == null) {
			throw new HabitacionNoEncontrada("Habitacion no encontrada en el sistema");
		}
		
		for (Cama c : habitacion.getCamas()) {
	        if (!c.isOcupada()) {
	            return c;
	        } 
	    }
		
		throw new CamaDisponibleNoEncontrada("Cama no encontrada");
	    
			
	}
	public Paciente buscarPaciente(String dni) throws Exception{

		for (Paciente p : this.pacientes) {
		        if (p.getDni().equals(dni)) {
		            return p;
		        }
		    }

		    throw new PacienteNoEncontrado("Paciente no encontrado en el sistema");
		}
	
	public void darDeAlta(Internacion internacion) {
		
		internacion.setEstado(EstadoInternacion.FINALIZADA);
		internacion.getCama().setOcupada(false);
		
	}
	
	public void registrarRegistro(Paciente paciente, RegistroMedico registro) {
	    this.historialMedico.add(registro);
	    paciente.agregarRegistro(registro);
	    
	    this.historialMedico.sort(Comparator.comparing(RegistroMedico::getFecha));
	}
	
	public void registrarAplicacion(AplicacionMedicamento aplicacion, Paciente paciente) throws Exception {
		
		String nombreMedicamento = aplicacion.getMedicamento().getNombre();
		
		if (paciente.getAlergias().contains(nombreMedicamento)) {
			throw new AlergiasIncompatible("No se puede aplicar por alergias");
		}
		
		this.aplicacionesMedicamento.add(aplicacion);
		
	}
	
	public void trasladarPaciente(String string, int i) throws Exception {
		
		Paciente paciente = buscarPaciente(string);
		
		Internacion internacionActiva = null;
		
		for (Internacion internacion : internaciones) {
	        if (internacion.getPaciente().equals(paciente) &&
	            internacion.getEstado() == EstadoInternacion.ACTIVA) {
	            internacionActiva = internacion;
	            break;
	        }
	    }
		
		if(internacionActiva == null) {
			throw new InternacionNoEncontrada("No hay internacion");
		}
		
		internacionActiva.getCama().setOcupada(false);
		
		Cama nueva = obtenerCamaDisponible(i);
    	nueva.setOcupada(true);
		
		internacionActiva.setCama(nueva);
		
	}
	
	public List<Internacion> obtenerInternacionesActivas() {
		
		List<Internacion> activas = new ArrayList<>();
		
		for(Internacion i : internaciones) {
			if(i.getEstado() == EstadoInternacion.ACTIVA) {
				activas.add(i);
			}
		}
		
		return activas;
		
	}
	
	public List<Habitacion> obtenerHabitacionesDisponibles() {
		
		List<Habitacion> disponibles = new ArrayList<>();
		
		for(Habitacion h : habitaciones.values()) {
			
			for(Cama c: h.getCamas()) {
				if(!c.isOcupada()) {
					disponibles.add(h);
					break;
				}
			}
			
		}
		
		return disponibles;
		
	}
	
	public HashSet<Paciente> getPacientes() {
		return pacientes;
	}
	public HashSet<Persona> getPersonal() {
		return personal;
	}
	public HashMap<Integer, Habitacion> getHabitaciones() {
		return habitaciones;
	}
	public HashMap<String, Medicamento> getMedicamentos() {
		return medicamentos;
	}
	public List<Internacion> getInternaciones() {
		return internaciones;
	}
	public List<RegistroMedico> getHistorialMedico() {
		return historialMedico;
	}
	public void setPacientes(HashSet<Paciente> pacientes) {
		this.pacientes = pacientes;
	}
	public List<AplicacionMedicamento> getAplicacionesMedicamento() {
		return aplicacionesMedicamento;
	}
	public void setPersonal(HashSet<Persona> personal) {
		this.personal = personal;
	}
	public void setHabitaciones(HashMap<Integer, Habitacion> habitaciones) {
		this.habitaciones = habitaciones;
	}
	public void setMedicamentos(HashMap<String, Medicamento> medicamentos) {
		this.medicamentos = medicamentos;
	}
	public void setInternaciones(List<Internacion> internaciones) {
		this.internaciones = internaciones;
	}
	public void setHistorialMedico(List<RegistroMedico> historialMedico) {
		this.historialMedico = historialMedico;
	}
	

	
	
	
	
	
}
