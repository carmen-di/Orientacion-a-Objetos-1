package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;

public class PoliticaFlexible implements PoliticaDeCancelacion {
    public double montoAReembolsar(Reserva reserva, LocalDate fechaCancelacion) {
        if (fechaCancelacion.isBefore(reserva.getPeriodo().getFrom())) {
            return reserva.calcularPrecio(); // Reembolsa el 100%
        }
        return 0.0;
    }


}