package ar.edu.unlp.info.oo1.ejercicio28;

import java.time.LocalDate;

public class RevistaDigital extends MaterialDigital {
	private int numero;

    public RevistaDigital(String titulo, LocalDate fechaIncorporacion, int numero, String nombreArchivo, double pesoArchivoMB) {
        super(titulo, fechaIncorporacion, nombreArchivo, pesoArchivoMB);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }
    
    protected String getCarpeta() {
    	return "revistas";
    }

}
