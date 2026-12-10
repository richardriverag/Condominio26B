Historias de Usuario - Módulo Check-in GRE

HU-01: Registro de entrada de visitantes en garita
Como Guardia de seguridad
Quiero registrar el ingreso de un visitante indicando fecha, hora de llegada, nombre, motivo de la visita y residente/inmueble de destino
Para mantener un control digital seguro de quién ingresa al condominio y reemplazar el cuaderno físico.

Contexto
Todo visitante que llega al condominio debe ser identificado en garita antes de permitirle el acceso, asociándolo a un residente e inmueble válidos.

Criterios de aceptación
- Dado que un visitante llega a la garita, cuando el guardia ingresa su nombre, documento, motivo de visita y selecciona al residente/inmueble destino, entonces el sistema registra la entrada con la fecha y hora automática del servidor.
- Dado que falta algún campo obligatorio (nombre, motivo o residente), cuando el guardia intenta guardar el registro, entonces el sistema bloquea el envío y muestra un mensaje indicando los campos faltantes.

Prioridad
Alta

Estimación
5 puntos de historia

Dependencias
GRB (Consulta de usuarios/residentes) y GRC (Consulta de inmuebles).

Notas
La fecha y hora de llegada no deben ser editables manualmente por el guardia para garantizar la integridad de la auditoría.

---

HU-02: Pre-registro y programación de visitas por el residente
Como Residente
Quiero programar con anticipación la llegada de un visitante desde la aplicación indicando su nombre, fecha estimada y motivo
Para agilizar su ingreso en garita sin tener que recibir llamadas de confirmación en el momento.

Contexto
Las visitas frecuentes o programadas (familiares, técnicos, entregas) generan congestión en puerta si el guardia debe llamar por citófono cada vez.

Criterios de aceptación
- Dado que un residente está autenticado, cuando completa el formulario de llegada programada con nombre del visitante y fecha, entonces el sistema guarda la visita en estado "Programada" y la muestra en la lista del guardia.
- Dado que una visita programada llega en la fecha indicada, cuando el guardia busca su nombre en garita, entonces puede confirmar el ingreso con un solo clic sin volver a digitar los datos.

Prioridad
Alta

Estimación
5 puntos de historia

Dependencias
GRB (Autenticación de residente).

Notas
Un residente puede cancelar una visita programada antes de que el visitante registre su ingreso.

---

HU-03: Notificación automática de llegadas al residente y seguridad
Como Residente
Quiero recibir una notificación inmediata cuando mi visitante programado o no programado llegue a la garita
Para estar informado en tiempo real y coordinar su recepción.

Contexto
Tanto en llegadas programadas como en visitas inesperadas, la comunicación rápida entre garita y residente evita demoras en el acceso.

Criterios de aceptación
- Dado que el guardia registra el ingreso de un visitante asociado a un residente, cuando se confirma el registro, entonces el sistema envía una notificación en tiempo real al residente correspondiente.
- Dado que un residente programa una visita, cuando se acerca la hora programada, entonces el personal de seguridad visualiza una alerta preventiva en su panel de garita.

Prioridad
Alta

Estimación
3 puntos de historia

Dependencias
HU-01, HU-02 y GRF (Módulo de Comunicación para envío de notificaciones).

Notas
Si el residente no responde en un tiempo configurable, el guardia puede escalar el aviso por citófono o llamada.

---

HU-04: Registro de salida de visitantes
Como Guardia de seguridad
Quiero registrar la hora de salida de un visitante que se encuentra dentro del condominio
Para saber en todo momento cuántas y cuáles personas externas permanecen dentro de las instalaciones.

Contexto
El control de acceso requiere trazabilidad completa desde el ingreso hasta la salida, especialmente útil ante auditorías o emergencias.

Criterios de aceptación
- Dado que un visitante tiene un ingreso activo (sin hora de salida), cuando el guardia presiona "Registrar salida" en su fila, entonces el sistema guarda la fecha y hora de salida y libera cualquier parqueadero de visita asignado.
- Dado que un visitante ya tiene registrada su salida, cuando se consulta el panel de "Visitas en curso", entonces el visitante ya no aparece en la lista activa.

Prioridad
Media

Estimación
3 puntos de historia

Dependencias
HU-01.

Notas
Si un visitante permanece más de 24 horas sin registrar salida, el sistema puede marcar el registro con una etiqueta visual de alerta para revisión.

---

HU-05: Consulta del historial de llegadas y visitas
Como Administrador o Residente
Quiero consultar el registro histórico de todas las llegadas filtrando por fecha, visitante o inmueble
Para auditar ingresos pasados y resolver cualquier novedad o incidente de seguridad.

Contexto
El administrador necesita visibilidad global de todo el condominio, mientras que el residente solo debe ver las visitas dirigidas a su propio inmueble.

Criterios de aceptación
- Dado que un Administrador accede al historial,
