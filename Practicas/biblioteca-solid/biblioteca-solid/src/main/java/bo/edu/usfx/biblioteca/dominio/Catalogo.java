package bo.edu.usfx.biblioteca.dominio;

import java.time.LocalDate;
import java.util.List;

public class Catalogo {
    private final List<Material> materiales;

    public Catalogo(List<Material> materiales) {
        this.materiales = materiales;
    }

    public List<String> prestarTodo(LocalDate hoy) {
        return materiales.stream()
                .filter(Material.Prestable.class::isInstance)
                .map(Material.Prestable.class::cast)
                .map(p -> ((Material) p).titulo() + "->" + p.prestar(hoy))
                .toList();
    }
}