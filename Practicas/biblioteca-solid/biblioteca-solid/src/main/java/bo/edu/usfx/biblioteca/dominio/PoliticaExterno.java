package bo.edu.usfx.biblioteca.dominio;

import bo.edu.usfx.biblioteca.legado.Usuario;
import java.math.BigDecimal;

public class PoliticaExterno implements PoliticaPrestamo {
    @Override public boolean aplicaA(Usuario u) { return "EXTERNO".equals(u.getTipo()); }
    @Override public int diasPermitidos() { return 3; }
    @Override public int maximoEjemplares() { return 1; }
    @Override public BigDecimal tarifaDiaria() { return new BigDecimal("5.0"); }
}