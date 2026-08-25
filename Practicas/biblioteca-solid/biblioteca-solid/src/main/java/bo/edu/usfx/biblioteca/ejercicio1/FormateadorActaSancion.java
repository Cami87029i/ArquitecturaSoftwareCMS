package bo.edu.usfx.biblioteca.ejercicio1;

import java.time.LocalDate;

public class FormateadorActaSancion {
    public static String formatear(String codigoUsuario, String tipoInfraccion, 
                                   int suspension, double reposicion, LocalDate habilitado) {
        return "ACTA DE SANCION\n"
             + "Usuario     : " + codigoUsuario + "\n"
             + "Infraccion  : " + tipoInfraccion + "\n"
             + "Suspension  : " + suspension + " dias\n"
             + "Reposicion  : Bs " + reposicion + "\n"
             + "Habilitado  : " + habilitado;
    }
}