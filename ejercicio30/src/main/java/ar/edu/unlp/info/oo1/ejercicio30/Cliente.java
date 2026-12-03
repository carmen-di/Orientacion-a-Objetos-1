package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
	private String nombre;
    private String direccion;
    private List<Envio> envios;

    public Cliente(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.envios = new ArrayList<>();
    }

    public void agregarEnvio(Envio envio) {
        this.envios.add(envio);
    }

    public List<Envio> getEnvios() {
        return new ArrayList<>(this.envios);
    }

    public abstract double getDescuento();

    public double montoAPagar(LocalDate inicio, LocalDate fin) {
    	double totalSinDescuento = this.envios.stream()
    			.filter(e -> e.estaEnPeriodo(inicio, fin))
    			.mapToDouble(e -> e.calcularCosto())
    			.sum();
    	return totalSinDescuento * (1.0 - this.getDescuento());
    }
}
