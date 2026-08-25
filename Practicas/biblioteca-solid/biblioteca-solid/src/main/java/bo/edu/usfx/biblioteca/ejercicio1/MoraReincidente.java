package bo.edu.usfx.biblioteca.ejercicio1;

public final class MoraReincidente implements TipoInfraccion {
    @Override 
    public String nombre() { 
        return "MORA_REINCIDENTE"; 
    }

    @Override 
    public int calcularDias(int diasRetraso, double valorEjemplar) { 
        return 120; 
    }

    @Override 
    public double calcularReposicion(double valorEjemplar) { 
        return valorEjemplar; 
    }
}