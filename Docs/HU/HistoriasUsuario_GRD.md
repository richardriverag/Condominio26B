HU-01: Consultar disponibilidad de áreas comunes

Como residente
Quiero consultar los horarios disponibles de un área común
Para elegir un horario antes de solicitar una reserva.

Contexto: El residente consulta la disponibilidad por espacio y fecha. El administrador también consulta esta información al gestionar los horarios.
Criterios de aceptación
- Dado que seleccioné un área común y una fecha, cuando consulto la disponibilidad, entonces el sistema me muestra qué horarios están disponibles y cuáles no.
- Dado que no hay horarios disponibles para el área y la fecha seleccionadas, cuando hago la consulta, entonces el sistema me informa que no hay horarios disponibles.
Prioridad: Alta
Estimación: 3 puntos
Dependencias: HU-07 y HU-04, para contar con un área registrada y sus horarios configurados.
Notas: Consultar disponibilidad no crea ni confirma una reserva. Caso: GRD-CU01.

HU-02: Solicitar una reserva

Como residente
Quiero solicitar la reserva de un área común para una fecha y un horario disponibles
Para pedir autorización para utilizar el espacio.

Contexto: La solicitud se registra como Pendiente hasta que el administrador la revise.
Criterios de aceptación
- Dado que elegí un horario disponible, cuando confirmo mi solicitud, entonces el sistema la registra como Pendiente y me envía un aviso.
- Dado que el horario dejó de estar disponible antes de que confirmara, cuando intento enviar mi solicitud, entonces el sistema no la registra y me indica que elija otro horario.
Prioridad: Alta
Estimación: 5 puntos
Dependencias: HU-01 para consultar disponibilidad y HU-06 para enviar el aviso.
Notas: El aviso de solicitud recibida no equivale a una aprobación. Caso: GRD-CU02.

HU-03: Cancelar una reserva

Como residente o administrador
Quiero cancelar una reserva que ya no se utilizará
Para dejar constancia de la cancelación y que el residente sepa que ya no cuenta con ese horario.

Contexto: El residente puede cancelar sus propias reservas y el administrador puede cancelar las del condominio que está autorizado a gestionar.
Criterios de aceptación
- Dado que tengo una reserva propia que se puede cancelar, cuando confirmo la cancelación, entonces su estado cambia a Cancelada y recibo un aviso.
- Dado que el administrador tiene permiso para cancelar una reserva, cuando confirma la cancelación, entonces su estado cambia a Cancelada y se avisa al residente titular.
- Dado que la reserva pertenece a otro residente, cuando intento cancelarla sin permisos de administrador, entonces el sistema impide la operación y conserva su estado.
Prioridad: Alta
Estimación: 3 puntos
Dependencias: HU-02 para disponer de una reserva registrada y HU-06 para enviar el aviso.
Notas: La cancelación conserva el registro; no lo elimina. Caso: GRD-CU03.

HU-04: Gestionar disponibilidad de un área común

Como administrador
Quiero configurar los horarios en que se puede reservar un área común
Para controlar cuándo está disponible para los residentes.

Contexto: El área común debe estar registrada. El administrador consulta sus horarios antes de modificarlos.
Criterios de aceptación
- Dado que el área está registrada, cuando habilito y guardo un horario, entonces aparece disponible para los residentes si no está ocupado.
- Dado que un horario libre no se podrá utilizar, cuando lo bloqueo y guardo el cambio, entonces deja de aparecer como disponible para nuevas solicitudes.
Prioridad: Alta
Estimación: 5 puntos
Dependencias: HU-07 como precondición y HU-01 para consultar los horarios actuales.
Notas: Gestionar horarios no modifica por sí solo las reservas existentes. Caso: GRD-CU04.

HU-05: Aprobar o rechazar una solicitud

Como administrador
Quiero aprobar o rechazar las solicitudes pendientes
Para decidir qué reservas se autorizan.

Contexto: El administrador revisa el área, la fecha y el horario antes de tomar una decisión.
Criterios de aceptación
- Dado que la solicitud está pendiente y el horario sigue disponible, cuando la apruebo, entonces su estado cambia a Aprobada y el residente recibe un aviso.
- Dado que la solicitud está pendiente, cuando la rechazo, entonces su estado cambia a Rechazada y el residente recibe un aviso.
- Dado que otra reserva ya fue aprobada para el mismo espacio y horario, cuando intento aprobar la solicitud, entonces el sistema impide la aprobación y me informa del conflicto.
Prioridad: Alta
Estimación: 5 puntos
Dependencias: HU-02 para contar con solicitudes pendientes y HU-06 para comunicar la decisión.
Notas: Solo se puede aprobar o rechazar una solicitud pendiente. Caso: GRD-CU05.

HU-06: Recibir notificaciones sobre mi reserva

Como residente
Quiero recibir un aviso al registrar mi solicitud y cuando cambie su estado
Para saber si puedo contar con el espacio en el horario elegido.

Contexto: El sistema envía el aviso automáticamente al residente titular de la reserva.
Criterios de aceptación
- Dado que registré correctamente una solicitud, cuando queda en estado Pendiente, entonces recibo un aviso que confirma su recepción.
- Dado que tengo una reserva registrada, cuando se aprueba, se rechaza o se cancela, entonces recibo un aviso que indica el espacio, la fecha, el horario y el nuevo estado.
Prioridad: Alta
Estimación: 3 puntos
Dependencias: Los avisos se activan desde HU-02, HU-03 y HU-05.
Notas: El diagrama no define si el aviso llega por correo o dentro del sistema; no hace falta asumir un canal. Caso: GRD-CU06.

HU-07: Gestionar áreas comunes

Como administrador
Quiero registrar y editar los datos de las áreas comunes del condominio
Para mantener actualizada la información de los espacios que los residentes pueden reservar.

Contexto: Aquí se gestionan los datos del espacio, como el nombre o la descripción. Los horarios se gestionan por separado en la HU-04.
Criterios de aceptación
- Dado que tengo permisos de administrador, cuando registro un área común con sus datos requeridos, entonces el sistema la guarda y la muestra en el listado de áreas.
- Dado que existe un área común registrada, cuando edito sus datos y guardo los cambios, entonces el sistema muestra la información actualizada sin modificar sus horarios ni sus reservas.
Prioridad: Alta
Estimación: 3 puntos
Dependencias: Ninguna dentro del módulo GRD.
Notas: Registrar el área permite configurarle horarios después; no la vuelve reservable automáticamente. Caso: GRD-CU07.