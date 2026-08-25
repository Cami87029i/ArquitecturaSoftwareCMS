package bo.edu.usfx.biblioteca.ejercicio1;

import java.time.LocalDate;

public interface CanalNotificacion {
    void notificar(String telefono, int suspension, LocalDate habilitado);
}