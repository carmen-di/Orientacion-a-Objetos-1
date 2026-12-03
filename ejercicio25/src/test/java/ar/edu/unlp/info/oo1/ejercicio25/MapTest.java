package ar.edu.unlp.info.oo1.ejercicio25;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MapTest {
	private Map<String, Integer> golesPorJugador;
	
	@BeforeEach
    void setUp() {
        golesPorJugador = new HashMap<>();
        golesPorJugador.put("Lionel Messi", 111);
        golesPorJugador.put("Gabriel Batistuta", 56);
        golesPorJugador.put("Kun Agüero", 42);
	}

	void testOperacionesSobreMap() {
        // Estado inicial: 3 entradas
        assertEquals(3, golesPorJugador.size());

        // b. Eliminar la entrada con clave "Kun Agüero"
        Integer valorEliminado = golesPorJugador.remove("Kun Agüero");
        assertEquals(42, valorEliminado);
        assertFalse(golesPorJugador.containsKey("Kun Agüero"));
        assertEquals(2, golesPorJugador.size());

        // c. Messi hizo 112 goles a día de la fecha; actualizar la cantidad de goles
        golesPorJugador.put("Lionel Messi", 112);
        assertEquals(112, golesPorJugador.get("Lionel Messi"));

        // d. Intentar repetir la clave "Gabriel Batistuta" y verificar que no genera un duplicado
        golesPorJugador.put("Gabriel Batistuta", 56);
        assertEquals(2, golesPorJugador.size()); // El número total de claves se mantiene en 2

        // e. Obtener la cantidad total de goles
        int totalGoles = golesPorJugador.values().stream()
                .mapToInt(Integer::intValue)
                .sum();

        assertEquals(168, totalGoles); // 112 (Messi) + 56 (Batistuta)
    }

}
