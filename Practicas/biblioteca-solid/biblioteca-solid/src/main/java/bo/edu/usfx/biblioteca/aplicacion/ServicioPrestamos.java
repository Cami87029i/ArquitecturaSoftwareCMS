package bo.edu.usfx.biblioteca.aplicacion;

import bo.edu.usfx.biblioteca.dominio.Notificador;
import bo.edu.usfx.biblioteca.dominio.PoliticaPrestamo;
import bo.edu.usfx.biblioteca.dominio.RepositorioPrestamos;
import bo.edu.usfx.biblioteca.legado.Libro;
import bo.edu.usfx.biblioteca.legado.Prestamo;
import bo.edu.usfx.biblioteca.legado.Usuario;

import java.time.LocalDate;

public class ServicioPrestamos {
    private final RepositorioPrestamos repositorio;
    private final Notificador notificador;
    private final PoliticaPrestamo politica;

    public ServicioPrestamos(RepositorioPrestamos repositorio, Notificador notificador, PoliticaPrestamo politica) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.politica = politica;
    }

    public Prestamo registrar(Usuario usuario, Libro libro, LocalDate hoy) {
        long activos = repositorio.activosDe(usuario).size();
        if (activos >= politica.maximoEjemplares()) {
            throw new IllegalStateException("El usuario alcanzo su limite de " + politica.maximoEjemplares() + " ejemplares");
        }
        LocalDate limite = hoy.plusDays(politica.diasPermitidos());
        Prestamo prestamo = new Prestamo(usuario, libro, hoy, limite);
        repositorio.guardar(prestamo);
        notificador.notificar(usuario.getCorreo(), "Préstamo registrado", "Devuelva hasta el " + prestamo.getFechaLimite());
        return prestamo;
    }
}