
# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar la reserva del laboratorio **para** liberar el mismo cuando no voy a usarlo.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva, cuando la cancela con al menos 1 hora de anticipación al inicio, entonces la reserva se elimina, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.

- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva, cuando intenta cancelarla con menos de 1 hora de anticipación, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».

- **CA-08 · Reserva de otra persona.** Dado una reserva de otro estudiante, cuando alguien intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».

- **CA-09 · Reserva inexistente.** Dado una reserva que no existe, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Que un docente o administrador cancele reservas de un estudiante.
