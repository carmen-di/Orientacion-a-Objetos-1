package ar.edu.unlp.info.oo1.ejercicio23;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PoliticaCancelacionTest {
	private Propiedad propiedad;
    private DateLapse periodo; 
    private Reserva reserva;

    @BeforeEach
    void setUp() {
        propiedad = new Propiedad("Calle 4 1500", "Alquiler temporario", 1000.0, new PoliticaFlexible());
        periodo = new DateLapse(LocalDate.of(2026, 10, 10), LocalDate.of(2026, 10, 15));
        reserva = propiedad.crearReserva(periodo);
    }
    
    // 1. Pruebas de Política Flexible
    @Test
    void testPoliticaFlexible() {
        // Cancelación previa al inicio
        LocalDate fechaCancelacion = LocalDate.of(2026, 10, 1);
        double reembolso = propiedad.cancelarReserva(reserva, fechaCancelacion);

        assertEquals(5000.0, reembolso); // 100% de reembolso
        assertTrue(propiedad.estaDisponible(periodo));
    }


    // 2. Pruebas de Política Moderada (Bordes)
    @Test
    void testPoliticaModerada() {
        propiedad.setPolitica(new PoliticaModerada());
        
        // Exactamente 7 días antes (3 de Nov) -> Reembolso 100%
        LocalDate fecha7DiasAntes = LocalDate.of(2026, 10, 3);
        double reembolso = propiedad.cancelarReserva(reserva, fecha7DiasAntes);

        assertEquals(5000.0, reembolso);
    }

    @Test
    void testPoliticaModeradaEntre2y6DiasAntes() {
        propiedad.setPolitica(new PoliticaModerada());

        // Exactamente 2 días antes (8 de Nov) -> Reembolso 50%
        LocalDate fecha2DiasAntes = LocalDate.of(2026, 10, 8);
        double reembolso = propiedad.cancelarReserva(reserva, fecha2DiasAntes);

        assertEquals(2500.0, reembolso); // 50% de $5000
    }

    @Test
    void testPoliticaModeradaMenosDe2DiasAntes() {
        propiedad.setPolitica(new PoliticaModerada());

        // 1 día antes (9 de Nov) -> Reembolso 0%
        LocalDate fecha1DiaAntes = LocalDate.of(2026, 10, 9);
        double reembolso = propiedad.cancelarReserva(reserva, fecha1DiaAntes);

        assertEquals(0.0, reembolso);
    }

    // 3. Pruebas de Política Estricta
    @Test
    void testPoliticaEstrictaSinReembolso() {
        propiedad.setPolitica(new PoliticaEstricta());

        // Cancelación con 30 días de anticipación -> 0% de reembolso
        LocalDate fechaAnticipada = LocalDate.of(2026, 9, 10);
        double reembolso = propiedad.cancelarReserva(reserva, fechaAnticipada);

        assertEquals(0.0, reembolso);
    }

    // 4. Intento de Cancelación en Curso / Pasada
    @Test
    void testCancelarReservaElMismoDiaOPosterior() {
        // Intento de cancelar el mismo día del inicio
        LocalDate mismoDia = LocalDate.of(2026, 10, 10);
        double reembolso = propiedad.cancelarReserva(reserva, mismoDia);

        assertEquals(0.0, reembolso);
        assertFalse(propiedad.estaDisponible(periodo)); // La reserva NO se debe haber eliminado
    }

}
