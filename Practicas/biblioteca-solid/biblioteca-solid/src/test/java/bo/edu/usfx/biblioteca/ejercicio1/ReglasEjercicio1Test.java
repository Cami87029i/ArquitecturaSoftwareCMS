package bo.edu.usfx.biblioteca.ejercicio1;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class ReglasEjercicio1Test {

    private final JavaClasses clases = new ClassFileImporter()
            .importPackages("bo.edu.usfx.biblioteca.ejercicio1");

    @Test
    @DisplayName("ArchUnit: Las interfaces del dominio deben ser publicas")
    void interfacesDebenSerPublicas() {
        ArchRule regla = classes()
                .that().areInterfaces()
                .should().bePublic();
        regla.check(clases);
    }

    @Test
    @DisplayName("ArchUnit: Ninguna clase del ejercicio1 debe usar java.sql directamente")
    void noUsaSqlDirecto() {
        ArchRule regla = noClasses()
                .should().dependOnClassesThat().resideInAPackage("java.sql..");
        regla.check(clases);
    }
}