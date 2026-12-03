package ar.edu.unlp.info.oo1.ejercicio26;

import java.util.List;
import java.util.ArrayList;

public class ClienteDeCorreo {
	private Carpeta inbox;
	private List<Carpeta> carpetas;
	
	public ClienteDeCorreo() {
		this.inbox = new Carpeta("Inbox");
		this.carpetas = new ArrayList<Carpeta>();
		this.carpetas.add(this.inbox);
	}
	
	public void agregarCarpeta(Carpeta carpeta) {
		this.carpetas.add(carpeta);
	}
	
	public void recibir(Email email) {
		this.inbox.agregarEmail(email);
	}
	
	public Email buscar(String texto) {
	    return this.carpetas.stream()
	            .map(c -> c.buscarEmail(texto))
	            .filter(e -> e != null)
	            .findFirst()
	            .orElse(null);
	}
	
	public int espacioOcupado() {
		return this.carpetas.stream().mapToInt(c -> c.tamanioCarpeta()).sum();
	}
	
	public Carpeta getInbox() {
	    return this.inbox;
	}
	
	// Cantidad total de emails en todas las carpetas
    public int cantidadTotalEmails() {
    	return this.carpetas.stream().mapToInt(c -> c.cantidadEmails()).sum();
    }
}
