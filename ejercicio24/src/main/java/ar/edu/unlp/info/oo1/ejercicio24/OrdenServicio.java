package ar.edu.unlp.info.oo1.ejercicio24;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenServicio extends Orden {
    private String descripcion;
    private int horas;
    private List<Tecnico> tecnicos;

    public OrdenServicio(LocalDate fecha, String domicilio, String descripcion, int horas) {
        super(fecha, domicilio);
        this.descripcion = descripcion;
        this.horas = horas;
        this.tecnicos = new ArrayList<>();
    }

    public void agregarTecnico(Tecnico tecnico) {
        this.tecnicos.add(tecnico);
    }

    public List<Tecnico> getTecnicos() {
        return new ArrayList<>(this.tecnicos);
    }

    public double calcularCosto() {
        double costoProductos = this.calcularCostoProductos();
        double costoManoDeObra = this.tecnicos.stream()
                .mapToDouble(t -> t.getValorHora() * this.horas)
                .sum();
        double total = costoProductos + costoManoDeObra;
        
        if (this.horas > 10) {
            total *= 0.90;
        }
        return total;
    }
}
