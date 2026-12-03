public PackPromo extends Suscripcion {
    private int cantidadDias;
    private double precioPorDia;

    public PackPromo(LocalDate fechaInicio, int cantidadDias, double precioPorDia) {
        super(fechaInicio);
        this.cantidadDias = cantidadDias;
        this.precioPorDia = precioPorDia;
    }

    public double calcularCostoBase() {
        return this.precioPorDia * this.cantidadDias;
    }
}