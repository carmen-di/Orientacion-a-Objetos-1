public abstract class Suscripcion {
    private LocalDate fechaInicio;

    public Suscripcion(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    private double calcularMontoConIVA(double valor) {
        double iva = valor * 0.21;
        return valor + iva;
    }

    private doublbe calcularRecargo(LocalDate fechaPago, double monto) {
        if (fechaPago.isAfter(this.fechaInicio))
            return monto * 0.3;
        return monto * 0.0;
    }

    public double montoAPagar(LocalDate fechaPago) {
        double costoBase = this.calcularCostoBase();
        double recargo = this.calcularRecargo(fechaPago, costoBase);
        return this.calcularMontoConIVA(costoBase + recargo);
    }

    protected abstract double calcularCostoBase();
} 