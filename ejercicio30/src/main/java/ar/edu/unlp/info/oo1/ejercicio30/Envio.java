package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public abstract class Envio {
	private LocalDate fechaDespacho;
    private String origen;
    private String destino;
    private double peso;

    public Envio(LocalDate fechaDespacho, String origen, String destino, double peso) {
        this.fechaDespacho = fechaDespacho;
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
    }

    public LocalDate getFechaDespacho() {
        return fechaDespacho;
    }

    public double getPeso() {
        return peso;
    }
    
    public boolean estaEnPeriodo(LocalDate inicio, LocalDate fin) {
        return (!fechaDespacho.isBefore(inicio)) && (!fechaDespacho.isAfter(fin));
    }

    public abstract double calcularCosto();
}
