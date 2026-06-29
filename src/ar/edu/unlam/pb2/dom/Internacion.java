package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Internacion {
	
	Paciente paciente;
	Cama cama;
	LocalDate fechaIngreso;
	LocalDate fechaAlta;
	EstadoInternacion estado;
	List<RegistroMedico> registros;
	List<AplicacionMedicamento> aplicaciones;
	public Internacion(Paciente paciente, Cama cama) {
		super();
		this.paciente = paciente;
		this.cama = cama;
		this.fechaIngreso = LocalDate.now();
		this.estado = EstadoInternacion.ACTIVA;
		this.registros = new ArrayList<>();
		this.aplicaciones = new ArrayList<>();
	}
	
	public int calcularDiasInternacion() {
		LocalDate fin = fechaAlta;
		if(fin == null) {
			fin = LocalDate.now();
		}
		return (int) ChronoUnit.DAYS.between(fechaIngreso, fin);
	}
	
	public double calcularCostoTotal() {
		double costoTotal = 1000 * calcularDiasInternacion();
		if(this.paciente.isTieneObraSocial()) {
			costoTotal *= 0.8;
		}
		return costoTotal;
	}
	
	public Paciente getPaciente() {
		return paciente;
	}
	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}
	public Cama getCama() {
		return cama;
	}
	public void setCama(Cama cama) {
		this.cama = cama;
	}
	public LocalDate getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(LocalDate fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	public EstadoInternacion getEstado() {
		return estado;
	}
	public void setEstado(EstadoInternacion estado) {
		this.estado = estado;
	}
	public List<RegistroMedico> getRegistros() {
		return registros;
	}
	public void setRegistros(List<RegistroMedico> registros) {
		this.registros = registros;
	}
	public List<AplicacionMedicamento> getAplicaciones() {
		return aplicaciones;
	}
	public void setAplicaciones(List<AplicacionMedicamento> aplicaciones) {
		this.aplicaciones = aplicaciones;
	}

	
	
	
	
	
}
