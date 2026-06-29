package ar.edu.unlam.pb2.dom;

public class Cama {
	Integer numero;
	boolean ocupada;
	public Cama(Integer numero, boolean ocupada) {
		super();
		this.numero = numero;
		this.ocupada = ocupada;
	}
	public boolean isOcupada() {
		return ocupada;
	}
	public void setOcupada(boolean ocupada) {
		this.ocupada = ocupada;
	}
	public Integer getNumero() {
		return numero;
	}
}
