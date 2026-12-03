package ar.edu.unlp.info.oo1.ejercicio31;

public class Venta {
	private double monto;
    private MedioPago medioPago;

    public Venta(double monto, MedioPago medioPago) {
        this.monto = monto;
        this.medioPago = medioPago;
    }

    public double getMonto() {
        return monto;
    }

    public MedioPago getMedioPago() {
        return medioPago;
    }

    public double calcularComision() {
        return this.medioPago.calcularComision(this.monto);
    }
	
}
