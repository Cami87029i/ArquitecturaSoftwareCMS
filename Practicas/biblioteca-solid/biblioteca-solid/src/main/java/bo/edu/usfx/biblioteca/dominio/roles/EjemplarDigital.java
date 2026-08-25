package bo.edu.usfx.biblioteca.dominio.roles;

public class EjemplarDigital implements Prestable, Descargable, Distribuible {
    @Override public void prestar(String codigoUsuario) {}
    @Override public void devolver(String codigoUsuario) {}
    @Override public byte[] descargarPdf() { return new byte[0]; }
    @Override public void enviarPorCorreo(String destinatario) {}
}