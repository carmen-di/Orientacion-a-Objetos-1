/* Clase Usuario */
public Usuario(String nombre) {
    this.nombre = nombre;
    this.alquileres = new ArrayList<Alquiler>();
}

/* Clase Alquiler */
public Alquiler(LocalDate fechaInicio, int cantidadDias, int, cantidadInquilinos, double costoPorDia) {
    this.fechaInicio = fechaInicio;
    this.cantidadDias = cantidadDias;
    this.cantidadInquilinos = cantidadInquilinos;
    this.costoPorDia = costoPorDia;
    this.servicios = new ArrayList<Servicio>();
}

/* Clase Servicio */
protected Servicio(LocalDate fechaContratada) {
    this.fechaContratada = fechaContratada;
}

/* Clase Traslado */
public Traslado(LocalDate fechaContratada, double distancia, double precioPorKm) {
    super(fechaContratada);
    this.distancia = distancia;
    this.precioPorKm = precioPorKm;
}


