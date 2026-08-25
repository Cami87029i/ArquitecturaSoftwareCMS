package bo.edu.usfx.biblioteca.dominio;

import bo.edu.usfx.biblioteca.legado.Usuario;
import java.math.BigDecimal;

public class PoliticaDocente implements PoliticaPrestamo {
    @Override public boolean aplicaA(Usuario u) { return "DOCENTE".equals(u.getTipo()); }
    @Override public int diasPermitidos() { return 15; }
    @Override public int maximoEjemplares() { return 5; }
    @Override public BigDecimal tarifaDiaria() { return new BigDecimal("1.0"); }
}