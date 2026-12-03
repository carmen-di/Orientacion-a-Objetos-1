package ar.edu.unlp.info.oo1.ejercicio35;

import java.time.LocalDate;

public class Estadia extends Servicio {
	private String destino;
    private double costoPorDia;
    private int cantidadPersonas;

    public Estadia(String destino, double costoPorDia, LocalDate fechaInicio, LocalDate fechaFin, int cantidadPersonas) {
        super(fechaInicio, fechaFin);
        this.destino = destino;
        this.costoPorDia = costoPorDia;
        this.cantidadPersonas = cantidadPersonas;
    }
    
    public double calcularCosto() {
    	return this.calcularDias() * costoPorDia * cantidadPersonas;
    }

}
