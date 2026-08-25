package bo.edu.usfx.biblioteca.ejercicio1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SistemaSancionesMockitoTest {

    @Mock private RepositorioSanciones repositorio;
    @Mock private CanalNotificacion notificador;

    private final LocalDate HOY = LocalDate.of(2026, 8, 25);

    @Test
    @DisplayName("DIP: guarda sancion mediante el puerto sin MySQL real")
    void guardaSancionSinBaseDatos() {
        SistemaSanciones servicio = new SistemaSanciones(repositorio, notificador);
        servicio.aplicarSancion("218123", "71234567", "DANNO_LEVE", 0, 100.0, HOY);

        verify(repositorio).guardar("218123", "DANNO_LEVE", 15, 50.0, HOY.plusDays(15));
    }

    @Test
    @DisplayName("DIP: notifica por canal sin proveedor SMS real")
    void notificaSinTwilio() {
        SistemaSanciones servicio = new SistemaSanciones(repositorio, notificador);
        servicio.aplicarSancion("218123", "71234567", "PERDIDA", 0, 200.0, HOY);

        verify(notificador).notificar(eq("71234567"), eq(90), eq(HOY.plusDays(90)));
    }

    @Test
    @DisplayName("DIP: extension MORA_REINCIDENTE calcula correctamente con dobles")
    void moraReincidenteCalculaSinInfraestructura() {
        SistemaSanciones servicio = new SistemaSanciones(repositorio, notificador);
        String acta = servicio.aplicarSancion("218123", "71234567", "MORA_REINCIDENTE", 0, 150.0, HOY);

        assertThat(acta).contains("Suspension  : 120 dias")
                        .contains("Reposicion  : Bs 150.0");
        verify(repositorio).guardar("218123", "MORA_REINCIDENTE", 120, 150.0, HOY.plusDays(120));
    }
}