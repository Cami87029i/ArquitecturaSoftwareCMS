package bo.edu.usfx.biblioteca.ejercicio1;

import java.time.LocalDate;

public class GeneradorSolvenciaHtml {
    public static String generar(String codigoUsuario, String nombre, LocalDate hoy) {
        return "<html><body><h1>SOLVENCIA BIBLIOTECARIA</h1>"
             + "<p>" + nombre + " (" + codigoUsuario + ") no registra sanciones pendientes.</p>"
             + "<p>Sucre, " + hoy + "</p></body></html>";
    }
}