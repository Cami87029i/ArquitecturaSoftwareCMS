package bo.edu.usfx.biblioteca.ejercicio1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SistemaSanciones {

    private final RepositorioSanciones repositorio;
    private final CanalNotificacion notificador;
    private final List<String> bitacora = new ArrayList<>();

    // Constructor por defecto para mantener compatibilidad hacia atras
    public SistemaSanciones() {
        this.repositorio = (cod, tipo, dias, monto, hasta) -> {
            String sql = "INSERT INTO sancion (codigo, tipo, dias, monto, hasta) VALUES ('"
                    + cod + "', '" + tipo + "', " + dias + ", " + monto + ", '" + hasta + "')";
            System.out.println("[MySQL jdbc:mysql://10.0.0.7:3306/biblioteca] " + sql);
            bitacora.add(sql);
        };
        this.notificador = (tel, dias, hasta) -> {
            System.out.println("[SMS Twilio +591" + tel + "] Suspension de " + dias + " dias hasta el " + hasta);
            bitacora.add("SMS:" + tel);
        };
    }

    // Constructor inyectado para desacoplamiento y pruebas con dobles (DIP)
    public SistemaSanciones(RepositorioSanciones repositorio, CanalNotificacion notificador) {
        this.repositorio = repositorio;
        this.notificador = notificador;
    }

    public int calcularSuspension(String tipoInfraccion, int diasRetraso, double valorEjemplar) {
        TipoInfraccion infraccion = TipoInfraccion.desde(tipoInfraccion);
        int dias = infraccion.calcularDias(diasRetraso, valorEjemplar);
        return Math.min(dias, 180);
    }

    public double calcularReposicion(String tipoInfraccion, double valorEjemplar) {
        return TipoInfraccion.desde(tipoInfraccion).calcularReposicion(valorEjemplar);
    }

    public String aplicarSancion(String codigoUsuario, String telefono, String tipoInfraccion,
                                 int diasRetraso, double valorEjemplar, LocalDate hoy) {
        int suspension = calcularSuspension(tipoInfraccion, diasRetraso, valorEjemplar);
        double reposicion = calcularReposicion(tipoInfraccion, valorEjemplar);
        LocalDate habilitado = hoy.plusDays(suspension);

        // Delegacion a los puertos de infraestructura
        repositorio.guardar(codigoUsuario, tipoInfraccion, suspension, reposicion, habilitado);
        notificador.notificar(telefono, suspension, habilitado);

        return FormateadorActaSancion.formatear(codigoUsuario, tipoInfraccion, suspension, reposicion, habilitado);
    }

    public String emitirSolvencia(String codigoUsuario, String nombre, LocalDate hoy) {
        System.out.println("[MySQL] SELECT COUNT(*) FROM sancion WHERE codigo = '" + codigoUsuario + "'");
        return GeneradorSolvenciaHtml.generar(codigoUsuario, nombre, hoy);
    }

    public List<String> getBitacora() { 
        return bitacora; 
    }
}