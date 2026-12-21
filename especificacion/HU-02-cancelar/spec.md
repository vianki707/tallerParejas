# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar la reserva del laboratorio **para** liberar el mismo porque no voy a usarlo.

## Criterios de aceptación
- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva, cuando la cancela con al menos 1 hora de anticipación al inicio (exactamente 1 hora antes sí se puede), entonces [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
  
- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva, cuando intenta cancelarla con menos de 1 hora de anticipación al inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».

  - **CA-08 · Reserva de otra persona.** Dado una reserva de otro estudiante, cuando alguien intenta cancelarla, entonces [COMPLETAR]. [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]

- **CA-09 · Reserva inexistente.** Dado un número de reserva que no existe, cuando un estudiante intenta cancelarlo, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».


## Fuera de alcance

- [COMPLETAR: algo que esta historia NO incluye]
