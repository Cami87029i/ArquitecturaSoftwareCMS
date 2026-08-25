package bo.edu.usfx.biblioteca.ejercicio1;

import java.time.LocalDate;

public interface RepositorioSanciones {
    void guardar(String codigoUsuario, String tipoInfraccion, int suspension, double reposicion, LocalDate habilitado);
}