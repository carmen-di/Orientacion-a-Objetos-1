package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PoliticaModerada implements PoliticaDeCancelacion {
	public double montoAReembolsar(Reserva reserva, LocalDate fecha) {
        LocalDate fechaInicio = reserva.getPeriodo().getFrom();
        if (!fecha.isBefore(fechaInicio)) {
            return 0.0;
        }
        long diasAnticipacion = ChronoUnit.DAYS.between(fecha, fechaInicio);

        if (diasAnticipacion >= 7) {
            return reserva.calcularPrecio(); // 100% si se cancela con >= 7 días
        } else if (diasAnticipacion >= 2) {
            return reserva.calcularPrecio() * 0.5; // 50% si se cancela entre 2 y 6 días antes
        }
        return 0.0; // Menos de 2 días
	}
}
