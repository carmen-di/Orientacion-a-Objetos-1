package ar.edu.unlp.info.oo1.ejercicio28;

import java.time.LocalDate;

public abstract class MaterialDigital extends Material implements Descargable {
	private String nombreArchivo;
	private double pesoArchivoMB;
	
	public MaterialDigital(String titulo, LocalDate fechaIncorporacion, String nombreArchivo, double pesoArchivoMB) {
        super(titulo, fechaIncorporacion);
        this.nombreArchivo = nombreArchivo;
        this.pesoArchivoMB = pesoArchivoMB;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public double tamanioEnMB() {
        return this.pesoArchivoMB;
    }

    protected abstract String getCarpeta();

    public String enlaceDeDescarga() {
        return "https://biblioteca.example.org/descargas/" + this.getCarpeta() + "/" + this.nombreArchivo;
    }

}
