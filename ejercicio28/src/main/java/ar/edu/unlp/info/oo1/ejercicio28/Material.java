package ar.edu.unlp.info.oo1.ejercicio28;

import java.time.LocalDate;

public abstract class Material {
	private String titulo;
	private LocalDate fechaIncorporacion;
	
	public Material(String titulo, LocalDate fechaIncorporacion) {
        this.titulo = titulo;
        this.fechaIncorporacion = fechaIncorporacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getFechaIncorporacion() {
        return fechaIncorporacion;
    }

    public int antiguedad() {
    	return LocalDate.now().getYear() - fechaIncorporacion.getYear();
    }
    
    public boolean incorporadoAntesDe(int anio) {
    	return fechaIncorporacion.getYear() < anio;
    }
}
