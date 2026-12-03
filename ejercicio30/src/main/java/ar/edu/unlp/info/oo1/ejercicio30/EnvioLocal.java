package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioLocal extends Envio {
	private boolean entregaRapida;

	public EnvioLocal(LocalDate fechaDespacho, String origen, String destino, double peso, boolean entregaRapida) {
		super(fechaDespacho, origen, destino, peso);
		this.entregaRapida = entregaRapida;
	}
	
	public double calcularCosto() {
		double costo = 1000.0;
        if (this.entregaRapida) {
            costo += 500.0;
        }
        return costo;
	}
	
}
