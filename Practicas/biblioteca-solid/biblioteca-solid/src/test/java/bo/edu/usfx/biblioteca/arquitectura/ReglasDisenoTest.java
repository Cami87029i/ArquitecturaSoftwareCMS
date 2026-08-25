package bo.edu.usfx.biblioteca.arquitectura;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

@DisplayName("Reglas de diseno verificadas automaticamente")
class ReglasDisenoTest {

    private static final JavaClasses CLASES = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages("bo.edu.usfx.biblioteca");

    @Test
    @DisplayName("R1 - el dominio no conoce la infraestructura (DIP)")
    void elDominioNoConoceLaInfraestructura() {
        ArchRule regla = noClasses()
                .that().resideInAPackage("..dominio..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..infraestructura..", "..persistencia..", "..ui..");

        regla.allowEmptyShould(true).check(CLASES);
    }

    @Test
    @DisplayName("R2 - nadie fuera de la infraestructura toca JDBC")
    void sinJdbcFueraDeLaInfraestructura() {
        ArchRule regla = noClasses()
                .that().resideOutsideOfPackages("..infraestructura..", "..legado..")
                .should().dependOnClassesThat()
                .resideInAPackage("java.sql..");

        regla.allowEmptyShould(true).check(CLASES);
    }

    @Test
    @DisplayName("R3 - los repositorios del dominio son interfaces (DIP)")
    void losRepositoriosSonInterfaces() {
        ArchRule regla = classes()
                .that().haveSimpleNameStartingWith("Repositorio")
                .and().resideInAPackage("..dominio..")
                .should().beInterfaces();

        regla.allowEmptyShould(true).check(CLASES);
    }

    @Test
    @DisplayName("R4 - ninguna clase usa UnsupportedOperationException (LSP / ISP)")
    void sinOperacionesNoSoportadas() {
        ArchRule regla = noClasses()
                .that().resideOutsideOfPackages("..legado..", "..ejercicio1..", "..ejercicio2..")
                .should().dependOnClassesThat()
                .areAssignableTo(UnsupportedOperationException.class);

        regla.allowEmptyShould(true).check(CLASES);
    }

    @Test
    @DisplayName("R5 - no existen clases 'Gestor' ni 'Manager' (SRP)")
    void sinClasesCajonDeSastre() {
        ArchRule regla = noClasses()
                .that().resideOutsideOfPackage("..legado..")
                .should().haveSimpleNameStartingWith("Gestor")
                .orShould().haveSimpleNameEndingWith("Manager")
                .orShould().haveSimpleNameEndingWith("Utils");

        regla.allowEmptyShould(true).check(CLASES);
    }

    @Test
    @DisplayName("R6 - el grafo de paquetes no tiene ciclos (ADP)")
    void sinDependenciasCiclicas() {
        slices().matching("bo.edu.usfx.biblioteca.(*)..")
                .should().beFreeOfCycles()
                .ignoreDependency("..legado..", "..presentacion..")
                .ignoreDependency("..presentacion..", "..legado..")
                .check(CLASES);
    }
}