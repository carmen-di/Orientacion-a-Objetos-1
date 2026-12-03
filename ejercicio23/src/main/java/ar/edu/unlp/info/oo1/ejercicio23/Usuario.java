package ar.edu.unlp.info.oo1.ejercicio23;
 
import java.util.ArrayList;
import java.util.List;
 
public class Usuario {
	private String nombre;
	private String direccion;
	private int dni;
	private List<Propiedad> propiedades;
 
	public Usuario(String nombre, String direccion, int dni) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.dni = dni;
		this.propiedades = new ArrayList<Propiedad>();
	}
 
	public void agregarPropiedad(Propiedad propiedad) {
		this.propiedades.add(propiedad);
	}
 
	public double calcularIngresos(DateLapse periodo) {
		return 0.75 * this.propiedades.stream()
				.mapToDouble(p -> p.precioReservasEn(periodo))
				.sum();
	}
}