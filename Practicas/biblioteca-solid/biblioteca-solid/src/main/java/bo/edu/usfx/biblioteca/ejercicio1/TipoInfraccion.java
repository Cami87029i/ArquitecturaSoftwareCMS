package bo.edu.usfx.biblioteca.ejercicio1;

public sealed interface TipoInfraccion permits Retraso, DannoLeve, DannoGrave, Perdida, PrestamoTerceros, MoraReincidente, InfraccionDesconocida {
    String nombre();
    int calcularDias(int diasRetraso, double valorEjemplar);
    double calcularReposicion(double valorEjemplar);

    static TipoInfraccion desde(String tipo) {
        return switch (tipo) {
            case "RETRASO" -> new Retraso();
            case "DANNO_LEVE" -> new DannoLeve();
            case "DANNO_GRAVE" -> new DannoGrave();
            case "PERDIDA" -> new Perdida();
            case "PRESTAMO_A_TERCEROS" -> new PrestamoTerceros();
            case "MORA_REINCIDENTE" -> new MoraReincidente();
            default -> new InfraccionDesconocida(tipo);
        };
    }
}

record Retraso() implements TipoInfraccion {
    @Override public String nombre() { return "RETRASO"; }
    @Override public int calcularDias(int diasRetraso, double v) { return diasRetraso * 2; }
    @Override public double calcularReposicion(double v) { return 0.0; }
}

record DannoLeve() implements TipoInfraccion {
    @Override public String nombre() { return "DANNO_LEVE"; }
    @Override public int calcularDias(int d, double v) { return 15; }
    @Override public double calcularReposicion(double v) { return 50.0; }
}

record DannoGrave() implements TipoInfraccion {
    @Override public String nombre() { return "DANNO_GRAVE"; }
    @Override public int calcularDias(int d, double v) { return 30; }
    @Override public double calcularReposicion(double v) { return v * 0.8; }
}

record Perdida() implements TipoInfraccion {
    @Override public String nombre() { return "PERDIDA"; }
    @Override public int calcularDias(int d, double v) { return 90; }
    @Override public double calcularReposicion(double v) { return v * 1.5; }
}

record PrestamoTerceros() implements TipoInfraccion {
    @Override public String nombre() { return "PRESTAMO_A_TERCEROS"; }
    @Override public int calcularDias(int d, double v) { return 60; }
    @Override public double calcularReposicion(double v) { return 0.0; }
}

record InfraccionDesconocida(String nombre) implements TipoInfraccion {
    @Override public int calcularDias(int d, double v) { return 0; }
    @Override public double calcularReposicion(double v) { return 0.0; }
}