package ar.edu.unlp.info.oo1.ejercicio24;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public abstract class Orden {
	private LocalDate fecha;
	private String domicilio;
    private List<Producto> productos;
    
    public Orden(LocalDate fecha, String domicilio) {
        this.fecha = fecha;
        this.domicilio = domicilio;
        this.productos = new ArrayList<>();
    }
    
    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }
    
    public LocalDate getFecha() {
        return fecha;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(this.productos);
    }
    
    protected double calcularCostoProductos() {
        return this.productos.stream()
                .mapToDouble(Producto::getCosto)
                .sum();
    }
    
    public abstract double calcularCosto();
}
