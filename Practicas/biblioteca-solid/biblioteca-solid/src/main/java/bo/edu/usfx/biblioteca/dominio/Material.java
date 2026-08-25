package bo.edu.usfx.biblioteca.dominio;

import java.time.LocalDate;

public sealed interface Material permits LibroGeneral, Revista, LibroReferencia {
    String signatura();
    String titulo();

    interface Prestable {
        LocalDate prestar(LocalDate hoy);
    }

    interface Renovable {
        LocalDate renovar(LocalDate limiteActual);
    }
}