package bo.edu.usfx.biblioteca.dominio.roles;

public class EjemplarFisico implements Prestable, Renovable, Reservable, Restaurable {
    @Override public void prestar(String codigoUsuario) {}
    @Override public void devolver(String codigoUsuario) {}
    @Override public void renovar(String codigoUsuario) {}
    @Override public void reservar(String codigoUsuario) {}
    @Override public void enviarARestauracion() {}
}