public PackPorUso extends Suscripcion {
    private int limiteGB;
    private double precioPorGB;

    public PackPromo(LocalDate fechaInicio, int limiteGB, double precioPorGB) {
        super(fechaInicio);
        this.limiteGB = limiteGB;
        this.precioPorGB = precioPorGB;
    }

    public double calcularCostoBase() {
        return this.precioPorGB * this.limiteGB;
    }
}