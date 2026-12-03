package ar.edu.unlp.info.oo1.ejercicio25;

import java.util.Objects;

public class Jugador {
    private String nombre;
    private String apellido;

    public Jugador(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Jugador jugador = (Jugador) o;
        return Objects.equals(nombre, jugador.nombre) &&
               Objects.equals(apellido, jugador.apellido);
    }

    public int hashCode() {
        return Objects.hash(nombre, apellido);
    }
}