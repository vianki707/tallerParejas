
# Plan técnico · HU-02

## Decisiones

- Clase `ServicioReservas` con el método `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- La hora actual se recibe como parámetro `ahora`, no se obtiene directamente del sistema, para facilitar las pruebas.
- La cancelación debe realizarse con al menos 1 hora de anticipación respecto al inicio de la reserva. Exactamente 1 hora antes sí se permite.
- CA-07: lanza `IllegalArgumentException` cuando se intenta cancelar con menos de 1 hora de anticipación.
- CA-08: lanza `IllegalStateException` cuando el estudiante intenta cancelar una reserva realizada por otra persona.
- CA-09: lanza `IllegalStateException` cuando la reserva no existe.
- Al cancelar correctamente, la reserva deja de ocupar el horario del laboratorio y deja de contar para el límite de reservas del estudiante.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`.
- Escribir pruebas JUnit para los criterios CA-06, CA-07, CA-08 y CA-09.
