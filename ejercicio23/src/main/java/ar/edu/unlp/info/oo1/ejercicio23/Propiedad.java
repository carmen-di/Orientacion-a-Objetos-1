package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Propiedad {
	private String direccion;
	private String nombre;
	private double precioPorNoche;
	private List<Reserva> reservas;
	private PoliticaDeCancelacion politica;

	public Propiedad(String direccion, String nombre, double precioPorNoche, PoliticaDeCancelacion politica) {
        this.direccion = direccion;
        this.nombre = nombre;
        this.precioPorNoche = precioPorNoche;
        this.politica = politica;
        this.reservas = new ArrayList<>();
    }

	public double getPrecioPorNoche() {
		return this.precioPorNoche;
	}
	
	public PoliticaDeCancelacion getPolitica() {
        return this.politica;
    }

    public void setPolitica(PoliticaDeCancelacion politica) {
        this.politica = politica;
    }

	public boolean estaDisponible(DateLapse periodo) {
		return this.reservas.stream().noneMatch(r -> r.seSuperponeCon(periodo));
	}

	public Reserva crearReserva(DateLapse periodo) {
		if (this.estaDisponible(periodo)) {
			Reserva reserva = new Reserva(periodo, this);
			this.reservas.add(reserva);
			return reserva;
		}
		return null;
	}

	public double precioReservasEn(DateLapse periodo) {
	    return this.reservas.stream()
	            .filter(r -> r.seSuperponeCon(periodo))
	            .mapToDouble(r -> r.calcularPrecio())
	            .sum();
	}
	
	/**
     * Cancela la reserva si la fecha es estrictamente anterior al inicio del período.
     * Elimina la reserva de la propiedad y retorna el monto reembolsado según la política.
     */
	
	public double cancelarReserva(Reserva reserva, LocalDate fechaCancelacion) {
		if (!fechaCancelacion.isBefore(reserva.getPeriodo().getFrom())) {
			return 0.0;
		}
		if (this.reservas.remove(reserva)) {
			return this.politica.montoAReembolsar(reserva, fechaCancelacion);
		}
		return 0.0;
	}
	
	public double cancelarReserva(Reserva reserva) {
        return this.cancelarReserva(reserva, LocalDate.now());
    }
}
