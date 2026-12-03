package ar.edu.unlp.info.oo1.ejercicio26;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EstadisticasCorreoTest {
	
	private ClienteDeCorreo cliente;
    private Carpeta trabajo;
    
    @BeforeEach
    void setUp() {
        cliente = new ClienteDeCorreo();
        trabajo = new Carpeta("Trabajo");
        cliente.agregarCarpeta(trabajo);
    }

    @Test
    void testValoresDeBordeCategorias() {
        String titulo = "T"; // 1 char
        
        // 300 total -> Pequeño (Borde Superior)
        Email pequenio = new Email(titulo, "A".repeat(299), LocalDate.now());
        assertEquals(300, pequenio.tamanio());
        assertEquals("Pequeño", pequenio.getCategoria());

        // 301 total -> Mediano (Borde Inferior)
        Email medianoInf = new Email(titulo, "A".repeat(300), LocalDate.now());
        assertEquals(301, medianoInf.tamanio());
        assertEquals("Mediano", medianoInf.getCategoria());

        // 500 total -> Mediano (Borde Superior)
        Email medianoSup = new Email(titulo, "A".repeat(499), LocalDate.now());
        assertEquals(500, medianoSup.tamanio());
        assertEquals("Mediano", medianoSup.getCategoria());

        // 501 total -> Grande (Borde Inferior)
        Email grande = new Email(titulo, "A".repeat(500), LocalDate.now());
        assertEquals(501, grande.tamanio());
        assertEquals("Grande", grande.getCategoria());
    }

    @Test
    void testCantidadTotalEmailsYCategorias() {
        Email e1 = new Email("Hola", "Mensaje corto", LocalDate.now()); // Pequeño
        Email e2 = new Email("Aviso", "A".repeat(400), LocalDate.now()); // Mediano

        cliente.recibir(e1); // Va a Inbox
        trabajo.agregarEmail(e2); // Va a Trabajo

        assertEquals(2, cliente.cantidadTotalEmails());

        Bag<String> categoriasInbox = cliente.getInbox().cantidadMailsPorCategoria();
        assertEquals(1, categoriasInbox.occurrencesOf("Pequeño"));
        assertEquals(0, categoriasInbox.occurrencesOf("Mediano"));

        Bag<String> categoriasTrabajo = trabajo.cantidadMailsPorCategoria();
        assertEquals(1, categoriasTrabajo.occurrencesOf("Mediano"));
    }

    @Test
    void testReporteEmailsPorDia() {
        LocalDate hoy = LocalDate.of(2026, 10, 11);
        LocalDate manana = LocalDate.of(2026, 10, 13);

        trabajo.agregarEmail(new Email("E1", "C1", hoy));
        trabajo.agregarEmail(new Email("E2", "C2", hoy));
        trabajo.agregarEmail(new Email("E3", "C3", manana));

        String reporte = trabajo.reporteEmailsPorDia();

        assertTrue(reporte.contains("11/10/2026 - 2 emails"));
        assertTrue(reporte.contains("13/10/2026 - 1 emails"));
    }

}
