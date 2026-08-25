package bo.edu.usfx.biblioteca.dominio;

import bo.edu.usfx.biblioteca.legado.Usuario;
import java.math.BigDecimal;

public class PoliticaEgresado implements PoliticaPrestamo {
    @Override public boolean aplicaA(Usuario u) { return "EGRESADO".equals(u.getTipo()); }
    @Override public int diasPermitidos() { return 5; }
    @Override public int maximoEjemplares() { return 2; }
    @Override public BigDecimal tarifaDiaria() { return new BigDecimal("3.0"); }
}