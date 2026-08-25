package bo.edu.usfx.biblioteca.dominio;

import bo.edu.usfx.biblioteca.legado.Usuario;
import java.math.BigDecimal;

public interface PoliticaPrestamo {
    BigDecimal TOPE = new BigDecimal("200.0");

    boolean aplicaA(Usuario usuario);
    int diasPermitidos();
    int maximoEjemplares();
    BigDecimal tarifaDiaria();

    default BigDecimal multa(long diasRetraso) {
        if (diasRetraso <= 0) return BigDecimal.ZERO;
        BigDecimal calculada = tarifaDiaria().multiply(BigDecimal.valueOf(diasRetraso));
        return calculada.min(TOPE);
    }
}