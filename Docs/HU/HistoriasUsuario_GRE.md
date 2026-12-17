Historias de usuario de Check-in y Control de Visitas
Condominio26B · Grupo E · Diseño de Software

Los actores, los casos de uso y sus relaciones se toman del diagrama actualizado del módulo GRE (Check-in y control de visitas) y de los contratos de integración definidos con GRB, GRC y GRF. El módulo gestiona el registro digital de ingresos y salidas en garita, el pre-registro de visitas por parte del residente, la asignación y configuración de parqueaderos de visita, la consulta del historial autorizado, la consulta de contactos de emergencia ante incidentes y la difusión de alertas rápidas diferenciando emergencias reales de simulacros.

Reglas compartidas propuestas
La garita confirma siempre al residente de destino y su unidad oficial validados por GRB (IControlAcceso) y GRC (IInmuebles), incluso cuando existen varios residentes activos en una misma unidad. Una visita programada genera como máximo un registro de ingreso. El reloj del servidor (IRelojServidor) fija de forma automática e inmutable la fecha y hora tanto de entrada como de salida. Registrar la salida cierra la visita y libera la plaza de parqueadero asignada en una sola operación.

El historial de ingresos es inmutable y su acceso está limitado a la unidad autorizada para el residente o al condominio administrado para el administrador. Cada evento que genera aviso (llegada de visitante, recordatorio de visita programada o alerta rápida) se solicita a GRF mediante IComunicacion con una claveEvento única para evitar duplicados; la aceptación de la solicitud por GRF no demuestra que el destinatario haya leído el mensaje. Las alertas de emergencia se distinguen explícitamente de los simulacros mediante el tipo (EMERGENCIA o SIMULACRO).

HU-E01: Registrar entrada de visitante en garita
Como guardia de seguridad

Quiero registrar el ingreso de un visitante indicando sus datos, motivo, unidad y residente de destino

Para mantener un control digital trazable de quién ingresa al condominio

Contexto
GRE-CU01 · Registrar entrada de visitante. Todo visitante que llega a la garita debe ser registrado y vinculado a una unidad activa de GRC y a un residente vigente de GRB. La fecha y hora de llegada son fijadas automáticamente por el servidor (IRelojServidor).

Criterios de aceptación
Dado que un visitante llega a garita y estoy autenticado como guardia activo, cuando ingreso su nombre, documento (si aplica), motivo de visita y selecciono la unidad y el residente de destino válidos, entonces el sistema registra el ingreso en estado «ACTIVO» con la fecha y hora del servidor y guarda el evento en auditoría.

Dado que la unidad seleccionada está inactiva en GRC o el residente no pertenece a ella según GRB, cuando intento guardar el registro, entonces el sistema bloquea la operación e informa el motivo.

Dado que falta algún campo obligatorio (nombre, motivo, unidad o residente de destino), cuando intento confirmar el ingreso, entonces el sistema impide el registro y señala los campos faltantes.

Dado que existen varios residentes activos en la misma unidad, cuando registro la entrada, entonces el sistema me exige seleccionar explícitamente al residente de destino.

Prioridad
Alta

Estimación
5 puntos de historia.

Dependencias
Identidad y validación de unidad/residente en GRB (IControlAcceso), unidad activa en GRC (IInmuebles), IRelojServidor y auditoría de GRE.

Notas
GRE-CU01. Incluye la validación de destino y el registro en AuditoriaCheckin. La fecha y hora de entrada no son editables manualmente por el guardia.

HU-E02: Programar llegada de visitante (Pre-registro)
Como residente

Quiero programar con anticipación la llegada de un visitante indicando nombre, fecha prevista y motivo

Para agilizar su ingreso en garita sin depender de llamadas de confirmación en el momento

Contexto
GRE-CU02 · Programar visita. El residente autenticado registra una VisitaProgramada asociada a su unidad autorizada. Puede cancelarla antes de que el visitante registre su ingreso en garita.

Criterios de aceptación
Dado que estoy autenticado como residente activo con unidad vigente en GRB, cuando completo el nombre del visitante, el motivo y la fecha/hora prevista, entonces el sistema guarda la visita en estado «PROGRAMADA» y la muestra en el listado del guardia.

Dado que tengo una visita en estado «PROGRAMADA» cuyo ingreso aún no se ha confirmado, cuando solicito cancelarla, entonces el sistema cambia su estado a «CANCELADA» y la retira de la lista de llegadas pendientes.

Dado que una visita ya fue confirmada como ingresada, cuando intento cancelarla, entonces el sistema impide la cancelación e indica que la visita ya tiene un ingreso activo.

Dado que intento programar una visita para una unidad a la que no pertenezco, cuando envío la solicitud, entonces el sistema deniega la operación por permisos.

Prioridad
Alta

Estimación
5 puntos de historia.

Dependencias
Autenticación y residencia vigente en GRB (IControlAcceso) y unidad activa en GRC (IInmuebles).

Notas
GRE-CU02. Una visita programada puede generar como máximo un RegistroIngreso.

HU-E03: Confirmar llegada de visita programada
Como guardia de seguridad

Quiero confirmar el ingreso de un visitante que cuenta con una visita programada

Para registrar su entrada rápidamente sin volver a digitar sus datos

Contexto
GRE-CU03 · Confirmar llegada de visita programada. El guardia localiza la VisitaProgramada vigente y confirma su llegada, generando un único RegistroIngreso con la hora del servidor.

Criterios de aceptación
Dado que existe una visita en estado «PROGRAMADA», cuando confirmo su llegada en garita, entonces el sistema genera un RegistroIngreso en estado «ACTIVO» con la fecha y hora del servidor, vincula la visita programada y actualiza su estado para impedir un segundo ingreso.

Dado que una visita programada ya generó un ingreso o fue cancelada, cuando intento confirmarla nuevamente, entonces el sistema bloquea la operación e informa que la visita ya no admite confirmación.

Dado que el visitante programado llega en vehículo y existen parqueaderos de visita disponibles, cuando confirmo la llegada, entonces puedo asignar una plaza disponible en el mismo flujo.

Prioridad
Alta

Estimación
3 puntos de historia.

Dependencias
HU-E01, HU-E02, IRelojServidor y auditoría de GRE.

Notas
GRE-CU03. Garantiza la regla de negocio: una visita programada origina como máximo un ingreso.

HU-E04: Registrar salida de visitante y liberar parqueadero
Como guardia de seguridad

Quiero registrar la salida de un visitante que se encuentra dentro del condominio

Para saber quién permanece en las instalaciones y liberar automáticamente el parqueadero si tenía uno asignado

Contexto
GRE-CU04 · Registrar salida de visitante. Registrar la salida cierra el RegistroIngreso con la hora de IRelojServidor y libera la plaza de visita asignada dentro de la misma operación.

Criterios de aceptación
Dado que un visitante tiene un ingreso en estado «ACTIVO», cuando registro su salida en garita, entonces el sistema guarda la fecha y hora de salida del servidor, cambia el estado a «FINALIZADO» y registra el evento en auditoría.

Dado que el visitante tenía una plaza de parqueadero de visita asignada, cuando registro su salida, entonces el sistema finaliza la asignación y pasa el parqueadero a estado «DISPONIBLE» en la misma operación.

Dado que un ingreso ya se encuentra en estado «FINALIZADO», cuando intento registrar nuevamente su salida, entonces el sistema impide la acción e informa que la visita ya fue cerrada.

Prioridad
Alta

Estimación
3 puntos de historia.

Dependencias
HU-E01, HU-E06, IRelojServidor y auditoría de GRE.

Notas
GRE-CU04. El cierre del ingreso y la liberación de la plaza se ejecutan de forma conjunta para evitar cupos retenidos.

HU-E05: Consultar historial de ingresos y visitas en curso
Como administrador, guardia o residente

Quiero consultar las visitas en curso y el historial de llegadas filtrando por fecha, visitante o unidad

Para auditar ingresos pasados o verificar quién se encuentra actualmente en el condominio según mis permisos

Contexto
GRE-CU05 · Consultar historial y visitas en curso. El acceso se filtra según PoliticaAccesoGRE y IControlAcceso de GRB: el administrador ve todo su condominio, el guardia consulta las visitas en curso para el control diario y el residente ve únicamente las visitas de su unidad autorizada.

Criterios de aceptación
Dado que estoy autenticado como administrador del condominio, cuando filtro el historial por fecha, visitante o unidad, entonces veo todos los registros coincidentes con entrada, salida, estado y guardia responsable.

Dado que estoy autenticado como residente, cuando consulto mi historial de visitas, entonces el sistema muestra únicamente las visitas dirigidas a mi unidad autorizada, sin acceso a información de otras unidades.

Dado que estoy autenticado como guardia, cuando abro el panel de visitas en curso, entonces veo los ingresos en estado «ACTIVO» para controlar salidas o apoyar una evacuación.

Dado que consulto el historial, cuando se muestran los registros, entonces no existe opción para editar ni eliminar ingresos pasados.

Prioridad
Media

Estimación
5 puntos de historia.

Dependencias
HU-E01 y permisos por unidad/condominio de GRB (IControlAcceso).

Notas
GRE-CU05. Mantiene la trazabilidad inmutable de las visitas en ConsultaHistorial.

HU-E06: Asignar parqueadero de visita al ingreso
Como guardia de seguridad

Quiero asignar un espacio de parqueadero de visita disponible al registrar a un visitante con vehículo

Para evitar que vehículos externos excedan la capacidad permitida o usen plazas de residentes

Contexto
Al registrar una entrada (HU-E01) o confirmar una visita programada (HU-E03), el guardia puede asignar una ParqueaderoVisita disponible respetando el LimiteParqueaderos vigente del condominio.

Criterios de aceptación
Dado que existen plazas de visita en estado «DISPONIBLE» y no se supera el límite configurado, cuando asigno una plaza a un ingreso activo, entonces el sistema crea la AsignacionParqueadero y marca la plaza como «OCUPADA».

Dado que no hay plazas disponibles o se alcanzó el límite máximo configurado, cuando intento asignar un parqueadero, entonces el sistema bloquea la asignación e informa «Sin cupos disponibles».

Dado que se registra la salida del visitante (HU-E04), cuando se cierra el ingreso, entonces la plaza asignada vuelve automáticamente a estado «DISPONIBLE».

Prioridad
Alta

Estimación
5 puntos de historia.

Dependencias
HU-E01, HU-E04 y HU-E07.

Notas
Extensión condicional (<<extend>>) de GRE-CU01 y GRE-CU03 cuando el visitante ingresa en vehículo.

HU-E07: Configurar límite de parqueaderos de visita
Como administrador

Quiero definir y actualizar el número máximo de parqueaderos de visita de mi condominio

Para mantener el control de cupos alineado con la capacidad física real

Contexto
GRE-CU06 · Configurar límite de parqueaderos. Solo el administrador autorizado por GRB (esAdminDeCondominio) puede modificar LimiteParqueaderos.

Criterios de aceptación
Dado que estoy autenticado como administrador del condominio, cuando establezco un número entero positivo mayor o igual a la cantidad de plazas actualmente ocupadas, entonces el sistema actualiza el límite máximo y registra el cambio en auditoría.

Dado que intento ingresar un valor negativo, cero con vehículos ocupando plazas o menor al número de plazas ocupadas actualmente, cuando guardo la configuración, entonces el sistema rechaza el cambio e indica el motivo.

Dado que un usuario sin rol de administrador intenta modificar el límite, cuando realiza la solicitud, entonces el sistema deniega la operación.

Prioridad
Media

Estimación
2 puntos de historia.

Dependencias
Permisos de administrador en GRB (IControlAcceso) y auditoría de GRE.

Notas
GRE-CU06. El cambio queda registrado con actor, fecha y valor en AuditoriaCheckin.

HU-E08: Notificar llegadas, recordatorios y alertas rápidas
Como guardia, administrador o residente

Quiero enviar alertas rápidas (diferenciando emergencia real de simulacro) y notificar llegadas o recordatorios de visita mediante GRF

Para mantener informada a la comunidad y responder oportunamente ante incidentes

Contexto
GRE-CU07 · Enviar alerta rápida. GRE utiliza IComunicacion de GRF enviando una SolicitudComunicacion con claveEvento única y el tipo correspondiente (VISITA, EMERGENCIA o SIMULACRO), obteniendo los destinatarios activos desde IDirectorio de GRB.

Criterios de aceptación
Dado que el guardia registra un ingreso vinculado a un residente, cuando se confirma el registro, entonces GRE solicita a GRF una notificación de tipo VISITA dirigida al residente de destino con claveEvento única.

Dado que un guardia o administrador activa una alerta rápida, cuando selecciona explícitamente «EMERGENCIA» o «SIMULACRO» e ingresa el mensaje, entonces el sistema registra la AlertaEmergencia, solicita a GRF la difusión masiva a los usuarios activos obtenidos de GRB (IDirectorio) y guarda el evento en auditoría.

Dado que un evento de visita o alerta ya fue enviado a GRF con la misma claveEvento, cuando se reintenta la operación, entonces no se genera una notificación duplicada.

Dado que se activa una alerta de tipo «EMERGENCIA», cuando consulto el panel de garita, entonces puedo visualizar la lista de visitantes en curso para apoyar la evacuación.

Prioridad
Alta

Estimación
5 puntos de historia.

Dependencias
HU-E01, HU-E02, IDirectorio de GRB y IComunicacion de GRF (GRF-CU08).

Notas
GRE-CU07 (generalizado en emergencia real y simulacro). La aceptación de la solicitud por GRF no demuestra que el destinatario haya leído el mensaje. Un fallo de envío no revierte el registro de ingreso ni la auditoría.

HU-E09: Consultar contacto de emergencia del residente desde garita
Como guardia de seguridad

Quiero consultar el contacto de emergencia registrado por un residente ante un incidente o visita sin respuesta

Para comunicarme rápidamente con la persona designada sin acceder a información administrativa sensible

Contexto
En Condominio26B_Clases.pdf, ControlGarita se integra con IContactoVisita de GRB para obtener el ContactoEmergencia (nombre y teléfono) de un residente cuando ocurre un incidente o emergencia en garita.

Criterios de aceptación
Dado que estoy autenticado como guardia activo y selecciono un residente involucrado en un ingreso o incidente, cuando solicito su contacto de emergencia, entonces el sistema consulta IContactoVisita en GRB y muestra únicamente el nombre y teléfono de emergencia registrados.

Dado que el residente no tiene un contacto de emergencia configurado en su perfil, cuando realizo la consulta, entonces el sistema informa que no existe contacto de emergencia registrado.

Dado que consulto el contacto de un residente desde garita, cuando se muestra el resultado, entonces no se exponen permisos internos, historial financiero ni datos de configuración administrativa.

Prioridad
Media

Estimación
2 puntos de historia.

Dependencias
IContactoVisita e IControlAcceso de GRB (HU-B06 y HU-B07).

Notas
Mantiene el principio de mínimo privilegio definido por GRB y complementa la gestión de seguridad de ControlGarita.