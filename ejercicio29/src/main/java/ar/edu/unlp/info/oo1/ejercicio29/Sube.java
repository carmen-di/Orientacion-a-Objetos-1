package ar.edu.unlp.info.oo1.ejercicio29;

public class Sube {
	private double saldo;
	
	public Sube(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public boolean recargar(double monto, MedioDePago medio) {
    	if (medio.autorizarPago(monto)) {
            this.saldo += monto;
            medio.pagar(monto);
            return true;
        }
        return false;
    }
}
