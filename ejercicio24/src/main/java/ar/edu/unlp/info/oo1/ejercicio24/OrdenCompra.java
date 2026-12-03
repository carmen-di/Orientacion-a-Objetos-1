package ar.edu.unlp.info.oo1.ejercicio24;

import java.time.LocalDate;

public class OrdenCompra extends Orden {
	private double precioEnvio;
	
	public OrdenCompra(LocalDate fecha, String domicilio, double precioEnvio) {
        super(fecha, domicilio);
        this.precioEnvio = precioEnvio;
    }
	
	public double calcularCosto() {
        double total = this.calcularCostoProductos();
        if (this.getProductos().size() >= 5) {
            total *= 0.90; 
        }
        return total;
    }
}
