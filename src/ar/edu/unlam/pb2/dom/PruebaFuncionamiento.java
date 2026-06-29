package ar.edu.unlam.pb2.dom;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.List;

public class PruebaFuncionamiento {

	@Test 
	public void registrarPacienteCorrectamente() throws Exception {
		
		Hospital hospital = new Hospital();
		
		Paciente paciente = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
		
		hospital.registrarPaciente (paciente);
		
		assertTrue(hospital.getPacientes().contains(paciente));
		
	}
	
	@Test
	public void registrarMedicoCorrectamente() {
		
		Hospital hospital = new Hospital();
		
		Persona medico = new Medico ("333" , "Juan", "Perez", LocalDate.of(1990, 1, 1), "otorrino");
		
		hospital.registrarPersonal(medico);
		
		assertTrue(hospital.getPersonal().contains(medico));
		
	}
	
	@Test
	public void registrarEnfermeroCorrectamente() {
		
		Hospital hospital = new Hospital();
		
		Persona enfermero = new Enfermero ("312" , "Juan", "Perez", LocalDate.of(1990, 1, 1), "guardia");
		
		hospital.registrarPersonal(enfermero);
		
		assertTrue(hospital.getPersonal().contains(enfermero));
	}
	
	@Test
	public void internarPacienteEnCamaDisponibleCorrectamente() throws Exception{
		
		Hospital hospital = new Hospital();
		
		Paciente paciente = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
		
		hospital.registrarPaciente (paciente);
		
		Habitacion habitacion = new Habitacion (1, TipoHabitacion.GENERAL);
		
		Cama cama = new Cama(1, false);
		
		habitacion.agregarCama(cama);
		
		hospital.agregarHabitacion(habitacion);
		
		hospital.internarPaciente("123" , 1);
		
		assertEquals(1, hospital.getInternaciones().size());
	    assertTrue(hospital.getInternaciones().get(0).getCama().isOcupada());
	    assertEquals(EstadoInternacion.ACTIVA, hospital.getInternaciones().get(0).getEstado());
		
	}
	
	@Test
	public void darPacienteInternadoDeAlta() throws Exception {
		
		Hospital hospital = new Hospital();
		
		Paciente paciente = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), true);
		
		hospital.registrarPaciente (paciente);
		
		Habitacion habitacion = new Habitacion (1, TipoHabitacion.GENERAL);
		
		Cama cama = new Cama(1, false);
		
		habitacion.agregarCama(cama);
		
		hospital.agregarHabitacion(habitacion);
		
		hospital.internarPaciente("123" , 1);
		
		Internacion internacion = hospital.getInternaciones().get(0);
		
		hospital.darDeAlta(internacion);
		
		assertEquals(EstadoInternacion.FINALIZADA , internacion.getEstado());
		
		assertFalse(internacion.getCama().isOcupada());
	}
	
	@Test
	public void calcularDiasDeInternacion() throws Exception {
		
		Hospital hospital = new Hospital();
		
		Paciente paciente = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), true);
		
		hospital.registrarPaciente (paciente);
		
		Habitacion habitacion = new Habitacion (1, TipoHabitacion.GENERAL);
		
		Cama cama = new Cama(1, false);
		
		habitacion.agregarCama(cama);
		
		hospital.agregarHabitacion(habitacion);
		
		hospital.internarPaciente("123" , 1);
		
		Internacion internacion = hospital.getInternaciones().get(0);
		
		internacion.setFechaIngreso(LocalDate.of(2024, 1, 1));
	    internacion.setFechaAlta(LocalDate.of(2024, 1, 6));
	    
	    int dias = internacion.calcularDiasInternacion();
	    
	    assertEquals(5, dias);
		
	}
	
	@Test
	public void calcularCostoTotalDeInternacionConObraSocial() {

	    Paciente paciente = new Paciente(
	        "123",
	        "Juan",
	        "Perez",
	        LocalDate.of(1990, 1, 1),
	        true
	    );

	    Cama cama = new Cama(1, true);

	    Internacion internacion = new Internacion(paciente, cama);

	    internacion.setFechaIngreso(LocalDate.of(2024, 1, 1));
	    internacion.setFechaAlta(LocalDate.of(2024, 1, 6));

	    double costo = internacion.calcularCostoTotal();


	    assertEquals(4000, costo, 0.01);
	}
	
	@Test
	public void registrarTratamientoEnHistorialMedico() throws Exception {
		
		Hospital hospital = new Hospital();
		
		Paciente paciente = new Paciente(
		        "123",
		        "Juan",
		        "Perez",
		        LocalDate.of(1990, 1, 1),
		        true        
		    );
		
		hospital.registrarPaciente(paciente);
		
		Persona medico = new Medico(
		        "M-001",
		        "Ana",
		        "Lopez",
		        LocalDate.of(1985, 5, 10),
		        "Clinica"
		    );
		
		Tratamiento tratamiento = new Tratamiento(LocalDate.now(), "Kinesiologia", medico , 5);
		
		hospital.registrarRegistro(paciente, tratamiento);
		
		assertEquals(1, hospital.getHistorialMedico().size());
		assertEquals(1, paciente.getHistorial().size());
	}
	
	@Test
	public void verificarOrdenCronologicoDelHistorialMedico() throws Exception {
		
		Hospital hospital = new Hospital();

	    Paciente paciente = new Paciente(
	        "123",
	        "Juan",
	        "Perez",
	        LocalDate.of(1990, 1, 1),
	        true
	    );

	    hospital.registrarPaciente(paciente);

	    Persona medico = new Medico(
	        "M1",
	        "Ana",
	        "Lopez",
	        LocalDate.of(1980, 1, 1),
	        "Clinica"
	    );

	    Tratamiento t1 = new Tratamiento(
	        LocalDate.of(2024, 1, 10),
	        "Tratamiento 1",
	        medico,
	        5
	    );

	    Tratamiento t2 = new Tratamiento(
	        LocalDate.of(2024, 1, 5),
	        "Tratamiento 2",
	        medico,
	        3
	    );

	    hospital.registrarRegistro(paciente, t1);
	    hospital.registrarRegistro(paciente, t2);

	    List<RegistroMedico> historial = hospital.getHistorialMedico();

	    assertEquals("Tratamiento 2", historial.get(0).getDescripcion());
	    assertEquals("Tratamiento 1", historial.get(1).getDescripcion());
		
	}
	
	@Test
	public void registrarAplicacionDeMedicamento() throws Exception {
		
		Hospital hospital = new Hospital();
		
		 Paciente paciente = new Paciente(
			        "123", "Juan", "Perez",
			        LocalDate.of(1990, 1, 1),
			        true
			    );
	    
	    Medicamento medicamento = new Medicamento("Ibuprofeno600" , 400.0);

	    AplicacionMedicamento aplicacion = new AplicacionMedicamento(
	        medicamento,
	        LocalDate.now() ,
	        1.0
	    );

	    hospital.registrarAplicacion(aplicacion , paciente);

	    assertEquals(1, hospital.getAplicacionesMedicamento().size());
	    assertEquals(medicamento , hospital.getAplicacionesMedicamento().get(0).getMedicamento());
		
	}
	
	@Test (expected = AlergiasIncompatible.class)
	public void noDeberiaPermitirAplicarMedicamentosSiEsAlergico() throws Exception {
		
		Hospital hospital = new Hospital();

	    Paciente paciente = new Paciente(
	        "123", "Juan", "Perez",
	        LocalDate.of(1990, 1, 1),
	        true
	    );

	    paciente.getAlergias().add("Ibuprofeno");

	    hospital.registrarPaciente(paciente);

	    Medicamento medicamento = new Medicamento("Ibuprofeno", 1000.0);

	    AplicacionMedicamento aplicacion = new AplicacionMedicamento(
	        medicamento,
	        LocalDate.now(),
	        400.0
	    );

	    hospital.registrarAplicacion(aplicacion, paciente);
		
	}
	
	@Test
	public void deberiaTrasladarPacienteEntreHabitaciones() throws Exception {
		
		Hospital hospital = new Hospital();

	    Paciente paciente = new Paciente(
	        "123", "Juan", "Perez",
	        LocalDate.of(1990, 1, 1),
	        true
	    );

	    hospital.registrarPaciente(paciente);

	    Habitacion h1 = new Habitacion(1, TipoHabitacion.GENERAL);
	    Habitacion h2 = new Habitacion(2, TipoHabitacion.GENERAL);

	    Cama c1 = new Cama(1, false);
	    Cama c2 = new Cama(2, false);

	    h1.agregarCama(c1);
	    h2.agregarCama(c2);

	    hospital.agregarHabitacion(h1);
	    hospital.agregarHabitacion(h2);

	    hospital.internarPaciente("123", 1);

	    hospital.trasladarPaciente("123", 2);

	    Internacion internacion = hospital.getInternaciones().get(0);
	    
	    assertEquals((Integer)2, internacion.getCama().getNumero());
	    
	    assertFalse(c1.isOcupada());
	    assertTrue(c2.isOcupada());
		
	}
	
	@Test
	public void obtenerListadoPacientesInternados() throws Exception {
		Hospital hospital = new Hospital();

	    Paciente p1 = new Paciente(
	        "1", "Juan", "Perez",
	        LocalDate.of(1990, 1, 1),
	        true
	    );

	    Paciente p2 = new Paciente(
	        "2", "Ana", "Lopez",
	        LocalDate.of(1995, 1, 1),
	        false
	    );

	    hospital.registrarPaciente(p1);
	    hospital.registrarPaciente(p2);

	    Habitacion h1 = new Habitacion(1, TipoHabitacion.GENERAL);

	    Cama c1 = new Cama(1, false);
	    Cama c2 = new Cama(2, false);

	    h1.agregarCama(c1);
	    h1.agregarCama(c2);

	    hospital.agregarHabitacion(h1);

	    hospital.internarPaciente("1", 1);
	    hospital.internarPaciente("2", 1);

	   // hospital.darDeAlta(hospital.getInternaciones().get(0));

	    List<Internacion> activas = hospital.obtenerInternacionesActivas();

	    assertEquals(2, activas.size());
	    assertEquals("1", activas.get(0).getPaciente().getDni());
	}
	
	@Test
	public void deberiaObtenerHabitacionesDisponibles() {
	    Hospital hospital = new Hospital();

	    Habitacion h1 = new Habitacion(1, TipoHabitacion.GENERAL);
	    Habitacion h2 = new Habitacion(2, TipoHabitacion.GENERAL);

	    Cama c1 = new Cama(1, false);
	    Cama c2 = new Cama(2, true);   // ocupada

	    Cama c3 = new Cama(3, false);

	    h1.agregarCama(c1);
	    h1.agregarCama(c2);

	    h2.agregarCama(c3);

	    hospital.agregarHabitacion(h1);
	    hospital.agregarHabitacion(h2);

	    List<Habitacion> disponibles = hospital.obtenerHabitacionesDisponibles();

	    assertEquals(2, disponibles.size());
	}
	
	@Test
	public void deberiaObtenerInternacionesActivas() throws Exception {
		
	    Hospital hospital = new Hospital();

	    Paciente p1 = new Paciente(
	        "1", "Juan", "Perez",
	        LocalDate.of(1990, 1, 1),
	        true
	    );

	    Paciente p2 = new Paciente(
	        "2", "Ana", "Lopez",
	        LocalDate.of(1995, 1, 1),
	        false
	    );

	    hospital.registrarPaciente(p1);
	    hospital.registrarPaciente(p2);

	    Habitacion h1 = new Habitacion(1, TipoHabitacion.GENERAL);

	    Cama c1 = new Cama(1, false);
	    Cama c2 = new Cama(2, false);

	    h1.agregarCama(c1);
	    h1.agregarCama(c2);

	    hospital.agregarHabitacion(h1);

	    hospital.internarPaciente("1", 1);
	    hospital.internarPaciente("2", 1);

	    hospital.darDeAlta(hospital.getInternaciones().get(0));

	    List<Internacion> activas = hospital.obtenerInternacionesActivas();

	    assertEquals(1, activas.size());
	    assertEquals("2", activas.get(0).getPaciente().getDni());
		
	}
	
	
	@Test (expected = PacienteDuplicado.class)
	public void noDeberiaPermitirUnPacienteDuplicado() throws Exception {
		Hospital hospital = new Hospital();
		
		Paciente paciente = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
		Paciente paciente2 = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
		
		hospital.registrarPaciente (paciente);
		hospital.registrarPaciente (paciente2);
	}
	
	@Test(expected = AlergiasIncompatible.class)
	public void noDeberiaPermitirMedicamentoPorAlergia() throws Exception {

	    Hospital hospital = new Hospital();

	    Paciente paciente = new Paciente(
	        "123", "Juan", "Perez",
	        LocalDate.of(1990, 1, 1),
	        true
	    );

	    paciente.getAlergias().add("Ibuprofeno");

	    hospital.registrarPaciente(paciente);

	    Medicamento medicamento = new Medicamento("Ibuprofeno", 1000.0);

	    AplicacionMedicamento aplicacion = new AplicacionMedicamento(
	        medicamento,
	        LocalDate.now(),
	        1.0
	    );

	    hospital.registrarAplicacion(aplicacion, paciente);
	}
	
	@Test(expected = PacienteNoEncontrado.class)
	public void noDeberiaPermitirUsarPacienteQueNoExiste() throws Exception {
		
		Hospital hospital = new Hospital();

		Paciente p1 = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
	    
	    hospital.registrarPaciente(p1);
	    
	   Paciente p2 = hospital.buscarPaciente("2");
	    
	   
		
	}
	
	@Test(expected = CamaDisponibleNoEncontrada.class)
	public void noDeberiaPermitirUsarCamasNoDisponibles() throws Exception {
		
		Hospital hospital = new Hospital();
		
		Paciente p1 = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
	    
	    Habitacion h1 = new Habitacion(1, TipoHabitacion.GENERAL);

	    Cama cama = new Cama(1, true);
	    
	    h1.agregarCama(cama);
	    
	    hospital.agregarHabitacion(h1);
	    
	    Cama cama2 = hospital.obtenerCamaDisponible(1);
	}
	
	@Test (expected = HabitacionNoEncontrada.class)
	public void noDeberiaPermitirUsarHabitacionesNoEncontradas () throws Exception {
		
		Hospital hospital = new Hospital();
		
		Paciente p1 = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
	    
	    Habitacion h1 = new Habitacion(1, TipoHabitacion.GENERAL);

	    Cama cama = new Cama(1, true);
	    
	    h1.agregarCama(cama);
	    
	    hospital.agregarHabitacion(h1);
	    
	    Cama cama2 = hospital.obtenerCamaDisponible(2);
		
	}
	
	@Test(expected = InternacionNoEncontrada.class)
	public void noDeberiaEncontrarInternacion () throws Exception {
		
		Hospital hospital = new Hospital();
		
		Paciente p1 = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
		
		hospital.registrarPaciente(p1);
		
		hospital.trasladarPaciente("123", 1);
	} 
	
	@Test(expected = PacienteYaInternado.class)
	public void noDeberiaPermitirInternarAQuienYaEstaInternada () throws Exception {
		Hospital hospital = new Hospital();
		
		Paciente p1 = new Paciente ("123" , "Juan", "Perez", LocalDate.of(1990, 1, 1), false);
		
	    Habitacion h1 = new Habitacion(1, TipoHabitacion.GENERAL);

	    Cama cama = new Cama(1, true);
	    Cama cama2 = new Cama(2, false);
	    
	    hospital.registrarPaciente(p1);
	    
	    h1.agregarCama(cama);
	    h1.agregarCama(cama2);
	    
	    hospital.agregarHabitacion(h1);
	    
	    hospital.internarPaciente("123", 1);
	    
	    hospital.internarPaciente("123", 1);
		
		
	}
	
	
	
}
