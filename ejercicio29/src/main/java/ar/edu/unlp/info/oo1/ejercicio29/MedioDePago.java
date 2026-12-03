package ar.edu.unlp.info.oo1.ejercicio29;

public interface MedioDePago {
	boolean autorizarPago(double monto);
    void pagar(double monto);
}
