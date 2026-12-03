package ar.edu.unlp.info.oo1.ejercicio24;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioTest {
	
	private Usuario juan;
	private Producto panelSolar;
    private Producto compostera;
    private Producto calefonSolar;
    private Tecnico lucia;

    @BeforeEach
    void setUp() {
    	juan = new Usuario("Juan Martínez", "Larrea 5800, Mar del Plata");
    	
    	panelSolar = new Producto("Panel Solar", "Reciclable", 35000.0, false);
        compostera = new Producto("Compostera", "Orgánico", 8000.0, true);
        calefonSolar = new Producto("Calefón Solar", "Reciclable", 50000.0, false);

        lucia = new Tecnico("Lucía Iraola", "Instalaciones Solares", 4500.0);   

    }
    
    @Test
    void testJuanMartinez() {
        // Orden de compra (Envío = $0)
        OrdenCompra ordenCompra = new OrdenCompra(LocalDate.now(), juan.getDomicilio(), 0.0);
        ordenCompra.agregarProducto(panelSolar);
        ordenCompra.agregarProducto(compostera);
        juan.agregarOrdenes(ordenCompra);

        // Orden de servicio (5 horas)
        OrdenServicio ordenServicio = new OrdenServicio(LocalDate.now(), juan.getDomicilio(), "Instalación de calefón solar", 5);
        ordenServicio.agregarProducto(calefonSolar);
        ordenServicio.agregarTecnico(lucia);
        juan.agregarOrdenes(ordenServicio);

        // Verificaciones
        assertEquals(43000.0, ordenCompra.calcularCosto()); // 35000 + 8000
        assertEquals(72500.0, ordenServicio.calcularCosto()); // 50000 + (5 * 4500)
    }
	
    @Test
    void testOrdenCompraDescuentoValoresBorde() {
        OrdenCompra compra = new OrdenCompra(LocalDate.now(), "Domicilio", 1000.0);

        // Borde inferior: 4 productos (1000 cada uno) + envío 1000 = 5000. Sin descuento.
        for (int i = 0; i < 4; i++) {
            compra.agregarProducto(new Producto("P" + i, "Mat", 1000.0, false));
        }
        assertEquals(4000.0, compra.calcularCosto());

        // Borde exacto: 5 productos -> Aplica 10% de descuento
        // Subtotal = 5000 productos + 1000 envío = 6000. Total con 10% desc = 5400.
        compra.agregarProducto(new Producto("P4", "Mat", 1000.0, false));
        assertEquals(4500.0, compra.calcularCosto());
    }

    @Test
    void testOrdenServicioDescuentoValoresBorde() {
        // Borde exacto 10 horas: Sin descuento
        // Costo = 10000 (producto) + (10 horas * 1000 valorHora) = 20000.
        OrdenServicio servicio10hs = new OrdenServicio(LocalDate.now(), "Domicilio", "Servicio", 10);
        servicio10hs.agregarProducto(new Producto("P1", "Mat", 10000.0, false));
        servicio10hs.agregarTecnico(new Tecnico("Tech", "Espec", 1000.0));
        
        assertEquals(20000.0, servicio10hs.calcularCosto());

        // Borde superior 11 horas: Aplica 10% de descuento
        // Costo base = 10000 + (11 * 1000) = 21000. Total con 10% desc = 18900.
        OrdenServicio servicio11hs = new OrdenServicio(LocalDate.now(), "Domicilio", "Servicio", 11);
        servicio11hs.agregarProducto(new Producto("P1", "Mat", 10000.0, false));
        servicio11hs.agregarTecnico(new Tecnico("Tech", "Espec", 1000.0));

        assertEquals(18900.0, servicio11hs.calcularCosto());
    }

}
