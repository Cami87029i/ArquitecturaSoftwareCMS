package bo.edu.usfx.biblioteca.dominio;

public record LibroReferencia(String signatura, String titulo) 
        implements Material {
    // Solo consulta en sala: no implementa Prestable
}