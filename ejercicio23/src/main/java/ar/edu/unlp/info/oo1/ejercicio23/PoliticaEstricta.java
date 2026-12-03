package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;

public class PoliticaEstricta implements PoliticaDeCancelacion {
    @Override
    public double montoAReembolsar(Reserva reserva, LocalDate fecha) {
        return 0.0; // No reembolsa nada
    }
}