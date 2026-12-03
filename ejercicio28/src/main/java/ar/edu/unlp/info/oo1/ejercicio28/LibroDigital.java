package ar.edu.unlp.info.oo1.ejercicio28;

import java.time.LocalDate;

public class LibroDigital extends MaterialDigital {
	private String autor;

    public LibroDigital(String titulo, LocalDate fechaIncorporacion, String autor, String nombreArchivo, double pesoArchivoMB) {
        super(titulo, fechaIncorporacion, nombreArchivo, pesoArchivoMB);
        this.autor = autor;
    }
    
    public String getAutor() {
        return autor;
    }

    protected String getCarpeta() {
        return "libros";
    }

}
