package ar.edu.unlp.info.oo1.ejercicio26;

import java.time.LocalDate;

import java.util.List;
import java.util.ArrayList;

public class Email {
	private String titulo;
	private String cuerpo;
	private List<Archivo> adjuntos;
	private LocalDate fecha;

    public Email(String titulo, String cuerpo, LocalDate fecha) {
        this.titulo = titulo;
        this.cuerpo = cuerpo;
        this.fecha = fecha;
        this.adjuntos = new ArrayList<Archivo>();
    }
    
    public Email(String titulo, String cuerpo) {
        this(titulo, cuerpo, LocalDate.now());
    }

	public String getTitulo() {
		return titulo;
	}

	public String getCuerpo() {
		return cuerpo;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public List<Archivo> adjuntos() {
		return new ArrayList<Archivo>(adjuntos);
	}
	
	public void agregarAdjunto(Archivo archivo) {
        this.adjuntos.add(archivo);
    }
	
	
	public int tamanio() {
	    return this.titulo.length() + this.cuerpo.length() + this.adjuntos.stream().mapToInt(a -> a.tamanio()).sum();
	}
	
	public boolean tieneTexto(String texto) {
	    if (texto == null || texto.isEmpty()) {
	        return false;
	    }
	    return (this.getTitulo().contains(texto) || this.getCuerpo().contains(texto));
	}
	
	public String getCategoria() {
        int tam = this.tamanio();
        if (tam <= 300) {
            return "Pequeño";
        } else if (tam <= 500) {
            return "Mediano";
        } else {
            return "Grande";
        }
    }
}
