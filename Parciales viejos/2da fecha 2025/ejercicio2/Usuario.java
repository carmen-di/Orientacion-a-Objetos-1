public class Usuario {
    private String nombre;
    private String email;
    private List<Suscripcion> suscripciones;

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
        this.suscripciones = new ArrayList<>();
    }

    public void agregarSuscripcion(Suscripcion s) {
        this.suscripciones.add(s);
    }

    public double montoAPagar(LocalDate fechaPago) {
        return this.suscripciones.stream()
                    .mapToDouble(s -> s.montoAPagar(fechaPago))
                    .sum();
    }
}