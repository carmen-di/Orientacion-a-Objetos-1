package ar.edu.unlp.info.oo1.ejercicio26;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.util.List;
import java.util.ArrayList;

public class Carpeta {
	private String nombre;
	private List<Email> emails;

	public Carpeta(String nombre) {
		this.nombre = nombre;
		this.emails = new ArrayList<Email>();
	}

	public String getNombre() {
		return this.nombre;
	}
	
	public void agregarEmail(Email email) {
		this.emails.add(email);
	}
	
	public Email buscarEmail(String texto) {
		return this.emails.stream()
	            .filter(e -> e.tieneTexto(texto))
	            .findFirst()
	            .orElse(null);
	}
	
	public void mover(Email email, Carpeta destino) {
		this.emails.remove(email);
		destino.agregarEmail(email);
	}
	
	public int tamanioCarpeta() {
		return this.emails.stream().mapToInt(e -> e.tamanio()).sum();
	}
	
	public List<Email> getEmails() {
		return new ArrayList<Email>(emails);
	}
	
	// Cantidad de emails que tiene una carpeta
	public int cantidadEmails() {
		return this.emails.size();
	}
	
	// 2. Cantidad de mails por categoría
    public Bag<String> cantidadMailsPorCategoria() {
    	Bag<String> bagCategorias = new BagImpl<>();
    	for (Email e: this.emails) {
    		bagCategorias.add(e.getCategoria());
    	}
    	return bagCategorias;
    }
    
    // 3. Reporte de emails por día
    public String reporteEmailsPorDia() {
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Bag<String> bagFechas = new BagImpl<>();

        for (Email e : this.emails) {
            bagFechas.add(e.getFecha().format(formatter));
        }

        StringBuilder reporte = new StringBuilder();

        for (String fechaFormateada : bagFechas) {
            int cantidad = bagFechas.occurrencesOf(fechaFormateada);
            // Evitamos agregar duplicados en el reporte si la iteración recorre todas las ocurrencias
            String linea = fechaFormateada + " - " + cantidad + " emails\n";
            if (!reporte.toString().contains(fechaFormateada)) {
                reporte.append(linea);
            }
        }
        return reporte.toString().trim();
    }
}
