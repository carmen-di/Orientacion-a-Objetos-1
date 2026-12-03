package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioInterurbano extends Envio{
	private double distanciaKm;

	public EnvioInterurbano(LocalDate fechaDespacho, String origen, String destino, double peso, double distanciaKm) {
		super(fechaDespacho, origen, destino, peso);
		this.distanciaKm = distanciaKm;
	}
	
	public double calcularCosto() {
		double precioPorGramo;
        if (this.distanciaKm < 100.0) {
            precioPorGramo = 20.0;
        } else if (this.distanciaKm <= 500.0) {
            precioPorGramo = 25.0;
        } else {
            precioPorGramo = 30.0;
        }
        return this.getPeso() * precioPorGramo;
	}
}
