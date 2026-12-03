Usuario Lautaro = new Usuario("Lautaro Gonzalez");

Alquiler alquiler1 = new Alquiler(LocalDate.of(2025, 01, 01), 5, 2, 5000)
alquiler1.agregarServicio(new Limpieza(LocalDate.of(2025, 01, 02), 3, 2000))
alquiler1.agregarServicio(new MediaPension(LocalDate.of(2025, 01, 01), 2, 2500))

Alquiler alquiler2 = new Alquiler(LocalDate.of(2025, 02, 15), 3, 1, 6000)
alquiler2.agregarServicio(new Traslado(LocalDate.of(2025, 02, 15), 10, 500))