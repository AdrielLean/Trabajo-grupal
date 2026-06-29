package ar.edu.unlam.pb2.dom;

import java.util.ArrayList;
import java.util.List;

public class Habitacion {
	
	Integer numero;
	TipoHabitacion tipo;
	List<Cama> camas;
	
	public Habitacion(Integer numero, TipoHabitacion tipo) {
		super();
		this.numero = numero;
		this.tipo = tipo;
		this.camas = new ArrayList<>();
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public TipoHabitacion getTipo() {
		return tipo;
	}

	public void setTipo(TipoHabitacion tipo) {
		this.tipo = tipo;
	}

	public List<Cama> getCamas() {
		return camas;
	}

	public void setCamas(List<Cama> camas) {
		this.camas = camas;
	}

	public void agregarCama(Cama cama) {
		
		this.camas.add(cama);
		
	}
	
	
	
}
