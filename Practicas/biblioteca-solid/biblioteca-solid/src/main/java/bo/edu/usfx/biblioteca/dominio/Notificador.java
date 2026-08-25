package bo.edu.usfx.biblioteca.dominio;

public interface Notificador {
    void notificar(String destino, String asunto, String mensaje);
}