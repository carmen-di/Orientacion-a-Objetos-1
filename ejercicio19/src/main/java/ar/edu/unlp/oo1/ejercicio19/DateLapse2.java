package ar.edu.unlp.oo1.ejercicio19;

import java.time.LocalDate;

public class DateLapse2 {
	private LocalDate from;
	private int sizeInDays;
	
	public DateLapse2(LocalDate from, int cantidad) {
		this.from = from;
		this.sizeInDays = cantidad;
	}
	
	public LocalDate getFrom() {
		return this.from;
	}
	
	public LocalDate getTo() {
		return this.from.plusDays(this.sizeInDays);
	}
	
	public int sizeInDays() {
		return this.sizeInDays;
	}
	
	public boolean includesDate(LocalDate other) {
		return (other.isEqual(from) || other.isAfter(from)) && (other.isEqual(this.getTo()) || other.isBefore(this.getTo()));
	}
}
