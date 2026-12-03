package ar.edu.unlp.info.oo1.ejercicio23;

public class Reserva {
	private DateLapse periodo;
	private Propiedad propiedad;

	public Reserva(DateLapse periodo, Propiedad propiedad) {
		this.periodo = periodo;
		this.propiedad = propiedad;
	}

	public DateLapse getPeriodo() {
		return this.periodo;
	}

	public boolean seSuperponeCon(DateLapse otroPeriodo) {
		return this.periodo.overlaps(otroPeriodo);
	}

	public double calcularPrecio() {
		return this.periodo.sizeInDays() * this.propiedad.getPrecioPorNoche();
	}
}