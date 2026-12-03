/* Clase Usuario */
public double totalGastado() {
    return this.alquileres.stream()
                .mapToDouble(a -> a.costoAlquiler())
                .sum();

}

/* Clase Alquiler */
public double costoAlquiler() {
    double costoServicios = this.servicios.stream().mapToDouble(s -> s.costo).sum();
    return (cantidadDias * costoPorDia) + costoServicios;
    
}