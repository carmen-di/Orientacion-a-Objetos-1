package ar.edu.unlp.info.oo1.ejercicio29;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tarjeta {
	private String numero;
    private String titular;
    private LocalDate vencimiento;
    private List<Compra> compras;

    public Tarjeta(String numero, String titular, LocalDate vencimiento) {
        this.numero = numero;
        this.titular = titular;
        this.vencimiento = vencimiento;
        this.compras = new ArrayList<>();
    }
    
    public boolean autorizarPago(double monto) {
        return true; 
    }
    
    public void pagar(double monto) {
    	this.compras.add(new Compra(LocalDate.now(), monto));
    }

}
