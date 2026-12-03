package ar.edu.unlp.info.oo1.ejercicio31;

public class Transferencia implements MedioPago {
	public double calcularComision(double monto) {
		return monto * 0.01;
    }
}
