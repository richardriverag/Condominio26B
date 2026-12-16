# Historias de Usuario — Módulo de Comunicación (GRF)

## HU-F01: Enviar mensajes a residentes

**Como** administrador
**Quiero** enviar mensajes dirigidos específicamente a los residentes
**Para** comunicar avisos particulares sobre su unidad o convivencia y asegurar que reciban la notificación correspondiente

### Contexto

El administrador utiliza el módulo de comunicación para contactar de forma dirigida a uno o varios residentes activos del condominio. Al confirmar el envío, el sistema registra el mensaje y ejecuta obligatoriamente la notificación hacia los destinatarios seleccionados (`GRF-CU08`).

### Criterios de aceptación

- Dado que inicio sesión como administrador y selecciono uno o varios residentes activos como destinatarios, cuando redacto el contenido del mensaje y confirmo el envío, entonces el sistema registra el mensaje con fecha y hora y genera automáticamente una notificación para cada residente seleccionado.
- Dado que intento enviar un mensaje a residentes sin seleccionar destinatarios o dejando el contenido vacío, cuando presiono enviar, entonces el sistema impide el envío y muestra un mensaje de validación indicando los campos obligatorios.
- Dado que un residente tiene estado inactivo en el sistema, cuando selecciono destinatarios para el mensaje, entonces el sistema restringe el envío hacia ese usuario.

### Prioridad

Alta

### Estimación

3 puntos de historia.

### Dependencias

Registro de usuarios con rol «Residente» activos y servicio de notificación (`GRF-CU08`).

### Notas

`GRF-CU01 · Enviar mensajes a residentes`. Incluye obligatoriamente `GRF-CU08 · Notificar a los destinatarios`.

---

## HU-F02: Enviar comunicados a trabajadores

**Como** administrador
**Quiero** enviar comunicados dirigidos a los trabajadores del condominio
**Para** transmitir instrucciones operativas o avisos laborales y garantizar que sean notificados oportunamente

### Contexto

El administrador requiere un canal formal para enviar instrucciones o novedades al personal operativo del condominio. El envío del comunicado incluye de forma automática el despacho de notificaciones a los trabajadores destinatarios (`GRF-CU08`).

### Criterios de aceptación

- Dado que inicio sesión como administrador y selecciono uno o varios trabajadores activos, cuando ingreso el texto del comunicado y confirmo el envío, entonces el sistema registra el comunicado y genera automáticamente la notificación correspondiente para cada destinatario.
- Dado que dejo vacío el cuerpo del comunicado o no selecciono trabajadores destinatarios, cuando intento confirmar la operación, entonces el sistema bloquea el envío y solicita completar la información requerida.
- Dado que un comunicado es enviado exitosamente, cuando consulto el registro de comunicaciones, entonces veo el detalle del comunicado, los destinatarios y el estado de sus notificaciones.

### Prioridad

Alta

### Estimación

3 puntos de historia.

### Dependencias

Registro de usuarios con rol «Trabajador» activos y servicio de notificación (`GRF-CU08`).

### Notas

`GRF-CU02 · Enviar comunicados a trabajadores`. Incluye obligatoriamente `GRF-CU08 · Notificar a los destinatarios`.

---

## HU-F03: Enviar mensajes globales

**Como** administrador
**Quiero** enviar mensajes globales a todos los miembros del condominio
**Para** difundir avisos generales o disposiciones comunitarias de manera masiva e inmediata

### Contexto

Cuando ocurre una novedad que involucra a toda la comunidad (residentes y trabajadores), el administrador envía un mensaje de alcance global. El sistema resuelve todos los usuarios activos del condominio y dispara las notificaciones correspondientes (`GRF-CU08`).

### Criterios de aceptación

- Dado que inicio sesión como administrador en el módulo de comunicación, cuando redacto un mensaje global y confirmo su envío, entonces el sistema registra el mensaje con alcance global y genera notificaciones para todos los residentes y trabajadores activos del condominio.
- Dado que intento enviar un mensaje global con el contenido vacío, cuando confirmo el envío, entonces el sistema rechaza la acción y muestra una alerta de campo obligatorio.
- Dado que existen usuarios inactivos en el sistema, cuando se ejecuta el envío de un mensaje global, entonces el sistema excluye de la notificación a los usuarios inactivos.

### Prioridad

Alta

### Estimación

5 puntos de historia.

### Dependencias

Listado de usuarios activos (residentes y trabajadores) y servicio de notificación (`GRF-CU08`).

### Notas

`GRF-CU03 · Enviar mensajes globales`. Incluye obligatoriamente `GRF-CU08 · Notificar a los destinatarios`.

---

## HU-F04: Enviar mensajes directos

**Como** usuario
**Quiero** enviar mensajes directos a otro usuario específico del sistema
**Para** mantener una comunicación privada, puntual y trazable dentro del condominio

### Contexto

Cualquier usuario autenticado (administrador, residente o trabajador) puede enviar un mensaje directo a otro usuario habilitado del condominio. Cada mensaje directo enviado dispara automáticamente una notificación hacia el receptor (`GRF-CU08`).

### Criterios de aceptación

- Dado que soy un usuario autenticado y activo, cuando selecciono un destinatario válido, escribo el mensaje y lo envío, entonces el sistema registra el mensaje directo y genera automáticamente la notificación al destinatario.
- Dado que intento enviarme un mensaje directo a mí mismo o dejo el contenido en blanco, cuando presiono enviar, entonces el sistema impide el registro y muestra un mensaje de validación.
- Dado que el destinatario recibe la notificación y abre el mensaje directo, cuando visualiza el contenido, entonces la notificación pasa a estado «Leída» registrando la fecha y hora de lectura.

### Prioridad

Media

### Estimación

3 puntos de historia.

### Dependencias

Autenticación de usuarios activos y servicio de notificación (`GRF-CU08`).

### Notas

`GRF-CU04 · Enviar mensajes directos`. Aplica a Administrador, Residente y Trabajador por herencia de Usuario. Incluye `GRF-CU08 · Notificar a los destinatarios`.

---

## HU-F05: Crear reporte y adjuntar evidencia

**Como** usuario
**Quiero** crear un reporte de incidencia o novedad con la opción de adjuntar evidencia
**Para** dejar constancia formal de un problema en el condominio y respaldarlo visualmente si es necesario

### Contexto

Cualquier usuario autenticado (administrador, residente o trabajador) puede registrar un reporte describiendo una novedad o incidencia (`GRF-CU05`). De forma opcional, durante la creación puede extender el flujo adjuntando archivos de evidencia (`GRF-CU09`).

### Criterios de aceptación

- Dado que soy un usuario autenticado y completo la descripción del reporte sin agregar archivos, cuando confirmo el envío, entonces el sistema registra el reporte en estado «Abierto» con su fecha de creación.
- Dado que estoy creando un reporte y selecciono adjuntar evidencia, cuando cargo uno o más archivos en formato válido y confirmo el registro, entonces el sistema almacena las evidencias y las vincula al reporte creado.
- Dado que intento adjuntar un archivo con formato no permitido o que supera el tamaño máximo, cuando selecciono el archivo, entonces el sistema rechaza el adjunto e informa el motivo sin perder la descripción ingresada.
- Dado que intento crear un reporte sin descripción, cuando confirmo el envío, entonces el sistema bloquea el registro y solicita detallar el reporte.

### Prioridad

Alta

### Estimación

5 puntos de historia.

### Dependencias

Autenticación de usuarios activos y almacenamiento de evidencias.

### Notas

`GRF-CU05 · Crear reporte`, extendido opcionalmente por `GRF-CU09 · Adjuntar evidencia`. Aplica a Administrador, Residente y Trabajador por herencia de Usuario.

---

## HU-F06: Modificar anuncios generales

**Como** administrador
**Quiero** modificar el título o contenido de los anuncios generales publicados previamente
**Para** corregir errores o actualizar información vigente para la comunidad

### Contexto

El administrador gestiona los anuncios generales del condominio. Cuando un anuncio publicado requiere actualizar fechas, horarios o detalles, el administrador lo edita directamente en el módulo de comunicación.

### Criterios de aceptación

- Dado que inicio sesión como administrador y selecciono un anuncio general vigente, cuando edito su título o contenido y guardo los cambios, entonces el sistema actualiza el anuncio, cambia su estado a «Modificado» y muestra la versión actualizada.
- Dado que intento guardar la edición dejando el título o el contenido vacíos, cuando confirmo los cambios, entonces el sistema impide guardar y conserva la versión anterior sin alteraciones.
- Dado que accedo al módulo como residente o trabajador, cuando consulto los anuncios generales, entonces no tengo acceso a la función de modificar anuncios.

### Prioridad

Media

### Estimación

2 puntos de historia.

### Dependencias

Control de acceso por rol («Administrador») y anuncios generales registrados.

### Notas

`GRF-CU06 · Modificar anuncios generales`. Solo el rol Administrador tiene permisos de edición.

---

## HU-F07: Eliminar anuncios generales

**Como** administrador
**Quiero** eliminar anuncios generales que ya no sean vigentes o hayan sido publicados por error
**Para** mantener la información del módulo de comunicación limpia y actualizada

### Contexto

El administrador retira del tablón los anuncios generales cuya vigencia ha terminado o que ya no resultan relevantes para los miembros del condominio.

### Criterios de aceptación

- Dado que inicio sesión como administrador y selecciono un anuncio general activo, cuando solicito su eliminación y confirmo la acción, entonces el sistema cambia el estado del anuncio a «Eliminado» y lo retira de la vista pública.
- Dado que solicito eliminar un anuncio general pero cancelo la confirmación, cuando cierro el aviso, entonces el anuncio permanece activo y visible sin modificaciones.
- Dado que un usuario sin rol «Administrador» intenta eliminar un anuncio general, entonces el sistema deniega la operación por restricción de permisos.

### Prioridad

Baja

### Estimación

2 puntos de historia.

### Dependencias

Control de acceso por rol («Administrador») y anuncios generales registrados.

### Notas

`GRF-CU07 · Eliminar anuncios generales`. Solo el rol Administrador puede ejecutar esta acción.
