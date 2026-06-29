package ar.edu.unlam.pb2.dom;

public class Medicamento {
	
	String nombre;
	Double costo;
	public Medicamento(String nombre, Double costo) {
		super();
		this.nombre = nombre;
		this.costo = costo;
	}
	public Double getCosto() {
		return costo;
	}
	public void setCosto(Double costo) {
		this.costo = costo;
	}
	public String getNombre() {
		return nombre;
	}
	
	
	
}
