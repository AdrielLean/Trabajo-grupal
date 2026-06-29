package ar.edu.unlam.pb2.dom;

import java.time.LocalDate;

public class AplicacionMedicamento {
	
	Medicamento medicamento;
	LocalDate fecha;
	Double dosis;
	
	public AplicacionMedicamento(Medicamento medicamento, LocalDate fecha, Double dosis) {
		super();
		this.medicamento = medicamento;
		this.fecha = fecha;
		this.dosis = dosis;
	}

	public Medicamento getMedicamento() {
		return medicamento;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public Double getDosis() {
		return dosis;
	}
	
}
