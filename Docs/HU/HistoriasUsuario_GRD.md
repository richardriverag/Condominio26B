## HU-D01

**Consultar disponibilidad reservable de espacios comunes · GRD-CU01**

**Como** residente o administrador,  
**quiero** consultar la disponibilidad de un espacio común por fecha,  
**para** elegir un horario antes de solicitar una reserva o revisar los horarios que administro.

**Contexto.** GRD calcula la disponibilidad con los horarios habilitados, las reservas que ocupan la franja y el estado físico y las restricciones que informa GRC.

**Criterios de aceptación**

- **Dado** que selecciono un espacio común y una fecha, **cuando** consulto su disponibilidad, **entonces** el sistema distingue los horarios disponibles de los que no se pueden reservar.
- **Dado** que una reparación o restricción física se cruza con una franja, **cuando** consulto esa fecha, **entonces** el sistema muestra la franja como no disponible.
- **Dado** que no hay horarios disponibles para el espacio y la fecha seleccionados, **cuando** realizo la consulta, **entonces** el sistema me lo informa.

**Prioridad y estimación.** Alta · 3 puntos.  
**Dependencias.** HU-D07 para contar con un espacio reservable, HU-D04 para sus horarios y GRC para el estado físico y las restricciones.

## HU-D02

**Solicitar una reserva · GRD-CU02**

**Como** residente,  
**quiero** solicitar la reserva de un espacio común para una fecha y un horario disponibles,  
**para** pedir autorización para utilizarlo.

**Contexto.** GRD valida con GRB que el residente esté autorizado en el condominio y comprueba la disponibilidad al enviar la solicitud. La solicitud queda **Pendiente** hasta que el administrador decida.

**Criterios de aceptación**

- **Dado** que estoy autorizado y la franja sigue disponible, **cuando** confirmo la solicitud, **entonces** el sistema la registra como **Pendiente** y solicita a GRF un aviso de recepción.
- **Dado** que la franja dejó de estar disponible, **cuando** intento enviar la solicitud, **entonces** el sistema impide el registro y me indica que elija otro horario.
- **Dado** que existe una restricción física que afecta la franja elegida, **cuando** intento enviar la solicitud, **entonces** el sistema impide el registro e informa el motivo.
- **Dado** que GRB indica que carezco de autorización para reservar en ese condominio, **cuando** intento enviar la solicitud, **entonces** el sistema impide el registro e informa el motivo.

**Prioridad y estimación.** Alta · 5 puntos.  
**Dependencias.** HU-D01, HU-D06, GRB y GRC.  
**Pendiente de acuerdo.** Definir si una solicitud pendiente bloquea temporalmente la franja y confirmar con GRA si alguna reserva requiere pago o depósito.

## HU-D03

**Cancelar una reserva · GRD-CU03**

**Como** residente titular o administrador autorizado,  
**quiero** cancelar una reserva que ya no se utilizará,  
**para** registrar la cancelación, liberar el horario cuando corresponda y avisar al residente titular.

**Contexto.** El residente puede cancelar sus propias reservas. El administrador puede cancelar las del condominio para el que tiene permiso. Ambos deben cumplir las reglas de estado y plazo de cancelación.

**Criterios de aceptación**

- **Dado** que soy titular de una reserva y esta cumple las condiciones de cancelación, **cuando** confirmo la operación, **entonces** el sistema cambia su estado a **Cancelada**, conserva el registro y solicita un aviso para mí.
- **Dado** que soy administrador autorizado y la reserva cumple las condiciones de cancelación, **cuando** confirmo la operación, **entonces** el sistema cambia su estado a **Cancelada**, conserva el registro y solicita un aviso para el residente titular.
- **Dado** que carezco de permiso para cancelar la reserva o que su estado o plazo impide la cancelación, **cuando** intento cancelarla, **entonces** el sistema conserva su estado e informa el motivo.
- **Dado** que una reserva bloquea una franja, **cuando** se cancela, **entonces** deja de bloquearla. La franja aparece disponible para nuevas solicitudes únicamente si sigue habilitada y ninguna otra reserva o restricción impide utilizarla.

**Prioridad y estimación.** Alta · 3 puntos.  
**Dependencias.** HU-D02, HU-D06 y GRB.  
**Pendiente de acuerdo.** Confirmar qué estados y plazos permiten cancelar. La propuesta actual contempla **Pendiente** y **Aprobada** antes de la fecha y hora de inicio.

## HU-D04

**Gestionar horarios de un espacio común · GRD-CU04**

**Como** administrador autorizado,  
**quiero** configurar los horarios en los que se puede reservar un espacio común,  
**para** controlar cuándo pueden solicitarlo los residentes.

**Contexto.** El espacio debe estar habilitado como reservable. Los horarios configurados se combinan con las reservas y las restricciones vigentes para calcular la disponibilidad de cada fecha.

**Criterios de aceptación**

- **Dado** que el espacio está habilitado como reservable, **cuando** guardo un horario, **entonces** el sistema registra la configuración y muestra como disponibles las franjas habilitadas que estén libres de reservas y restricciones que impidan utilizarlas.
- **Dado** que una franja libre debe bloquearse, **cuando** guardo el bloqueo, **entonces** el sistema deja de ofrecerla para nuevas solicitudes.
- **Dado** que una reparación afecta una fecha e intervalo concretos de un horario recurrente, **cuando** se consulta la disponibilidad, **entonces** el sistema muestra como no disponibles las franjas que se cruzan con esa restricción y calcula normalmente la disponibilidad de las demás fechas.
- **Dado** que un cambio de horario afecta una reserva existente, **cuando** guardo la configuración, **entonces** el sistema conserva el registro y el estado de esa reserva.

**Prioridad y estimación.** Alta · 5 puntos.  
**Dependencias.** HU-D07, HU-D01, GRB y GRC.  
**Pendiente de acuerdo.** Definir si la app impedirá guardar una franja puntual con una restricción vigente o permitirá guardarla y mostrarla como no disponible mientras dure la restricción. Las reservas afectadas por restricciones físicas se atienden en HU-D08.

## HU-D05

**Aprobar o rechazar una solicitud · GRD-CU05**

**Como** administrador autorizado,  
**quiero** aprobar o rechazar las solicitudes pendientes,  
**para** decidir qué reservas se autorizan y comunicar el resultado al residente.

**Contexto.** El administrador revisa el espacio, la fecha y el horario solicitados. Al intentar aprobar, GRD vuelve a comprobar la disponibilidad de la franja.

**Criterios de aceptación**

- **Dado** que tengo permiso, la solicitud está **Pendiente** y la franja sigue disponible, **cuando** confirmo la aprobación, **entonces** el sistema cambia su estado a **Aprobada** y solicita un aviso para el residente titular.
- **Dado** que tengo permiso y la solicitud está **Pendiente**, **cuando** confirmo el rechazo, **entonces** el sistema cambia su estado a **Rechazada** y solicita un aviso para el residente titular.
- **Dado** que existe una reserva aprobada para el mismo espacio cuyo intervalo se traslapa con el solicitado, o una restricción que impide utilizarlo, **cuando** intento aprobar la solicitud, **entonces** el sistema impide la aprobación e informa el motivo.
- **Dado** que dos administradores intentan aprobar simultáneamente solicitudes para el mismo espacio con horarios que se traslapan, **cuando** se procesan ambas operaciones, **entonces** como máximo una queda **Aprobada** y el sistema informa del conflicto en la otra.
- **Dado** que carezco de permiso o que la solicitud ya no está **Pendiente**, **cuando** intento aprobarla o rechazarla, **entonces** el sistema conserva su estado e informa el motivo.

**Prioridad y estimación.** Alta · 5 puntos.  
**Dependencias.** HU-D02, HU-D06, GRB y GRC.

## HU-D06

**Recibir notificaciones sobre mi reserva · GRD-CU06**

**Como** residente,  
**quiero** recibir un aviso cuando se registra mi solicitud y cuando cambia su estado,  
**para** saber qué ocurrió con mi reserva y si puedo contar con el espacio.

**Contexto.** GRD solicita el aviso mediante `IComunicacion`. GRF gestiona su entrega al residente titular.

**Criterios de aceptación**

- **Dado** que mi solicitud se registró correctamente, **cuando** queda **Pendiente**, **entonces** recibo un aviso que confirma su recepción.
- **Dado** que tengo una reserva registrada, **cuando** se aprueba, rechaza o cancela, **entonces** recibo un aviso con el espacio, la fecha, el horario y el nuevo estado.
- **Dado** que una reparación o restricción afecta mi reserva, **cuando** se registra una acción acordada sobre ella en HU-D08, **entonces** recibo un aviso que identifica la reserva e indica qué ocurrió.
- **Dado** que un evento de mi reserva ya generó un aviso, **cuando** se reintenta comunicar ese mismo evento, **entonces** recibo un único aviso por ese evento.

**Prioridad y estimación.** Alta · 3 puntos.  
**Dependencias.** HU-D02, HU-D03, HU-D05, HU-D08 y GRF.  
**Pendiente de acuerdo.** Confirmar con GRF qué dato se usará para reconocer un evento repetido. El aviso por restricciones se vincula a las acciones que se acuerden en HU-D08.

## HU-D07

**Habilitar espacios comunes para reserva · GRD-CU07**

**Como** administrador autorizado,  
**quiero** habilitar como reservables los espacios comunes que ya existen en el catálogo de GRC,  
**para** que puedan ofrecerse a los residentes en los horarios que configure.

**Contexto.** GRC administra el catálogo y los datos físicos del espacio. GRD usa su identificador para guardar la configuración de reserva. Los horarios se gestionan mediante HU-D04.

**Criterios de aceptación**

- **Dado** que tengo permiso y el espacio existe en GRC y cumple las condiciones físicas aplicables, **cuando** lo habilito, **entonces** GRD guarda la configuración con el identificador de GRC y muestra el espacio en el listado de espacios reservables.
- **Dado** que carezco de permiso, el espacio no existe en el catálogo o no cumple las condiciones aplicables, **cuando** intento habilitarlo, **entonces** el sistema impide la operación e informa el motivo.
- **Dado** que acabo de habilitar un espacio que todavía carece de horarios configurados, **cuando** un residente consulta su disponibilidad, **entonces** el sistema informa que no hay franjas disponibles.

**Prioridad y estimación.** Alta · 3 puntos.  
**Dependencias.** GRB para los permisos y GRC para el catálogo y el estado físico.

## HU-D08

**Gestionar reservas afectadas por una restricción · GRD-CU08**

**Como** administrador autorizado,  
**quiero** identificar y gestionar las reservas aprobadas que se cruzan con una reparación o restricción de un espacio,  
**para** atender las reservas afectadas e informar a sus titulares.

**Contexto.** GRC proporciona el identificador del espacio y el intervalo de la restricción. GRD cruza esos datos con las reservas aprobadas.

**Criterios de aceptación**

- **Dado** que GRC registra una restricción para un espacio y un intervalo, **cuando** consulto las reservas afectadas, **entonces** el sistema muestra las reservas **Aprobadas** de ese espacio cuyos horarios se traslapan con la restricción.
- **Dado** que carezco de autorización para gestionar reservas en el condominio, **cuando** intento acceder a esta operación, **entonces** el sistema impide el acceso.
- **Si el equipo acuerda permitir la cancelación**, **dado** que una reserva está afectada y puedo cancelarla, **cuando** confirmo la operación, **entonces** se aplican las reglas de HU-D03 y se solicita el aviso correspondiente al titular.
- **Si el equipo acuerda permitir la reprogramación**, **dado** que selecciono una nueva franja para la reserva afectada, **cuando** intento confirmar el cambio, **entonces** el sistema vuelve a validar la disponibilidad. Si la nueva franja está disponible, registra el cambio y solicita el aviso al titular. Si está ocupada o restringida, informa el motivo y conserva los datos de la reserva.

**Prioridad y estimación.** Alta · 5 puntos.  
**Dependencias.** GRB, GRC y HU-D06. HU-D03 aplica si se acuerda la cancelación de reservas afectadas.  
**Pendiente de acuerdo.** Confirmar con el equipo y con GRC qué acciones estarán disponibles para las reservas afectadas.