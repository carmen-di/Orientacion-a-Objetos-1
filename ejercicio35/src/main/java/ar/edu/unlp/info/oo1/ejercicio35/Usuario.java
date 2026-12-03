package ar.edu.unlp.info.oo1.ejercicio35;

import java.util.List;
import java.util.ArrayList;

public class Usuario {
	private String nombre;
	private List<Servicio> servicios;
	
	public Usuario(String nombre) {
		this.nombre = nombre;
		this.servicios = new ArrayList<>();
	}
	
	public void agregarServicio(Servicio s) {
		servicios.add(s);
	}
	
	public double calcularCostoTotal() {
		return servicios.stream()
				.mapToDouble(s -> s.calcularCosto())
				.sum();
	}
}
