package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioInternacional extends Envio{
	private boolean entregaRapida;

	public EnvioInternacional(LocalDate fechaDespacho, String origen, String destino, double peso,
			boolean entregaRapida) {
		super(fechaDespacho, origen, destino, peso);
		this.entregaRapida = entregaRapida;
	}
	
	public double calcularCosto() {
		double costoBase = 5000.0;
        double precioPorGramo = (this.getPeso() <= 1000.0) ? 10.0 : 12.0;
        double costoTotal = costoBase + (this.getPeso() * precioPorGramo);

        if (this.entregaRapida) {
            costoTotal += 800.0;
        }
        return costoTotal;
	}
}
