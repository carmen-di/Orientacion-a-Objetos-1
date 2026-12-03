package ar.edu.unlp.info.oo1.ejercicio35;

import java.time.LocalDate;

public class AlquilerAuto extends Servicio {
	private double costoPorKm;
    private double kilometrosRecorridos;
    private double costoDiarioSeguro;
    private String tipoVehiculo;

    public AlquilerAuto(double costoPorKm, double kilometrosRecorridos, LocalDate fechaInicio, LocalDate fechaFin, String tipoVehiculo, double costoDiarioSeguro) {
        super(fechaInicio, fechaFin);
        this.costoPorKm = costoPorKm;
        this.kilometrosRecorridos = kilometrosRecorridos;
        this.tipoVehiculo = tipoVehiculo;
        this.costoDiarioSeguro = costoDiarioSeguro;
    }
    
    public double calcularCosto() {
    	return (costoPorKm * kilometrosRecorridos) + (this.calcularDias() * costoDiarioSeguro);
    }

}
