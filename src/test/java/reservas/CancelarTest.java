
package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertThrows;

import java.time.LocalDateTime;

import org.junit.Test;

/**
 * Pruebas de la HU-02 · Cancelar una reserva.
 */
public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();

    @Test
    public void cancelarReservaConUnaHoraDeAnticipacion() {
        // Verifica: CA-06

        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 9, 0);
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 8, 0);

        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);
        servicio.reservar("ana", "LAB-2",
                LocalDateTime.of(2026, 12, 10, 11, 0), 1);

        servicio.cancelar(reserva.getId(), "ana", ahora);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));

        // Ana puede realizar una nueva reserva porque la cancelada ya no cuenta.
        Reserva nueva = servicio.reservar("ana", "LAB-3",
                LocalDateTime.of(2026, 12, 10, 13, 0), 1);

        assertEquals("ana", nueva.getEstudiante());
    }

    @Test
    public void cancelarReservaConMenosDeUnaHoraSeRechaza() {
        // Verifica: CA-07

        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 9, 0);
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 8, 30);

        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(reserva.getId(), "ana", ahora)
        );

        assertEquals(
                "Solo se puede cancelar con al menos 1 hora de anticipación",
                e.getMessage()
        );
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08

        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 9, 0);
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 8, 0);

        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalStateException e = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "luis", ahora)
        );

        assertEquals(
                "Solo quien hizo la reserva puede cancelarla",
                e.getMessage()
        );
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09

        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 8, 0);

        IllegalStateException e = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(999, "ana", ahora)
        );

        assertEquals("La reserva no existe", e.getMessage());
    }
}
