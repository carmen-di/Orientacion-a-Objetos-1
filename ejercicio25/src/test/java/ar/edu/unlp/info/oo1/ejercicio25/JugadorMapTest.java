package ar.edu.unlp.info.oo1.ejercicio25;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class JugadorMapTest {

    private Map<Jugador, Integer> golesPorJugador;
    private Jugador messi;
    private Jugador batistuta;
    private Jugador aguero;

    @BeforeEach
    void setUp() {
        golesPorJugador = new HashMap<>();
        messi = new Jugador("Lionel", "Messi");
        batistuta = new Jugador("Gabriel", "Batistuta");
        aguero = new Jugador("Kun", "Agüero");

        golesPorJugador.put(messi, 111);
        golesPorJugador.put(batistuta, 56);
        golesPorJugador.put(aguero, 42);
    }

    @Test
    void testOperacionesConObjetoClave() {
        // Verificar inserción inicial
        assertEquals(3, golesPorJugador.size());

        // b. Eliminar usando una nueva instancia con los mismos datos (demuestra que hashCode/equals funciona)
        Jugador agueroClon = new Jugador("Kun", "Agüero");
        Integer golesBorrados = golesPorJugador.remove(agueroClon);

        assertEquals(42, golesBorrados);
        assertFalse(golesPorJugador.containsKey(aguero));
        assertEquals(2, golesPorJugador.size());

        // c. Actualizar la cantidad de goles de Messi
        golesPorJugador.put(messi, 112);
        assertEquals(112, golesPorJugador.get(messi));

        // d. Intentar agregar un jugador equivalente a Batistuta y verificar que no se duplica la clave
        Jugador batistutaClon = new Jugador("Gabriel", "Batistuta");
        golesPorJugador.put(batistutaClon, 56);

        assertEquals(2, golesPorJugador.size());

        // e. Obtener la cantidad total de goles
        int totalGoles = golesPorJugador.values().stream()
                .mapToInt(Integer::intValue)
                .sum();

        assertEquals(168, totalGoles);
    }
}