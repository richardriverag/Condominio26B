# Historias de usuario de Gestión de Inmuebles

**Condominio26B · Grupo C · Diseño de Software**

Los actores, los casos de uso y sus relaciones se toman del diagrama actualizado del módulo GRC. C administra el inventario físico del condominio: condominios, edificios, unidades privativas y espacios comunes. GRD administra la disponibilidad reservable y las reservas de espacios comunes; GRB proporciona identidades, roles y permisos; GRA procesa los cobros; y GRF distribuye los avisos solicitados por GRC.

### Reglas compartidas propuestas

GRC mantiene una sola definición oficial de cada condominio, edificio, unidad privativa y espacio común. GRD consulta esos registros y no vuelve a registrar los espacios comunes.

Cada referencia externa conserva los identificadores oficiales `condominioId`, `edificioId`, `unidadId`, `espacioId`, `propietarioId`, `agendaId`, `restriccionId` y `comunicacionId`. Una mudanza modifica la vigencia de la residencia, pero no cambia la identidad del propietario ni el historial de titularidad.

`RegistroPropiedad` conserva `propietarioId`, porcentaje de participación, fecha de inicio y fecha de fin o vigencia. Se permiten copropiedades y traspasos, siempre que el historial anterior permanezca consultable.

Los departamentos solo pueden registrarse con dos o tres dormitorios. Suites, estudios y locales comerciales se registran con su tipo correspondiente. El estado físico se distingue de la disponibilidad reservable.

Las reparaciones y los eventos fortuitos se registran con tipos diferentes. Una restricción física tiene un intervalo de inicio y fin. GRD consulta esas restricciones para calcular la disponibilidad de sus reservas y determinar si existen reservas afectadas.

GRC puede agendar únicamente inmuebles privativos. Las reservas de espacios comunes, sus horarios, aprobaciones, cancelaciones y reprogramaciones corresponden a GRD.

GRC solicita avisos a GRF cuando una reparación, un evento fortuito o un cambio de agenda afecta a personas o reservas. GRF valida destinatarios y realiza la entrega; la aceptación del canal no demuestra lectura.

Cuando una agenda genera un cobro, GRA procesa el pago y GRC registra el resultado recibido. GRC no mantiene un catálogo alterno de pagos.

El historial conserva los cambios de estado, propiedad, catálogo, restricciones y agendas en orden cronológico. Un cambio administrativo de estado puede registrarse sin crear una reparación o un evento fortuito.

---

## HU-C01: Administrar inmuebles y espacios comunes

**Caso de uso:** GRC-CU01
**Actor principal:** Administrador.

### Historia de usuario

**Como** administrador del condominio
**Quiero** registrar y administrar edificios, unidades privativas y espacios comunes
**Para** mantener un inventario físico único y conocer el estado actual de las instalaciones.

### Criterios de aceptación

- **Dado** que el administrador dispone de la información de un nuevo edificio, unidad o espacio común, **cuando** registra sus datos con el condominio correspondiente, **entonces** el elemento queda asociado a un identificador único y disponible para consulta.

- **Dado** que se registra un departamento, **cuando** se informa el número de dormitorios, **entonces** el sistema solo acepta los valores 2 o 3.

- **Dado** que existe un inmueble o espacio común registrado, **cuando** el administrador consulta o modifica sus datos, **entonces** el sistema conserva su historial y muestra únicamente la información vigente.

- **Dado** que un espacio común ya está registrado en GRC, **cuando** GRD consulta sus datos, **entonces** recibe el identificador, las características, el estado físico y no crea un segundo registro.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Identidad y permisos de GRB, identificadores compartidos e integración de consulta con GRD.

### Notas

GRC es responsable del inventario físico. GRD administra las reservas, no el catálogo físico.

---

## HU-C02: Actualizar catálogo

**Caso de uso:** GRC-CU02
**Actor principal:** Administrador.

### Historia de usuario

**Como** administrador del condominio
**Quiero** mantener actualizadas las características, servicios y normas de los inmuebles y espacios comunes
**Para** proporcionar información confiable sobre las instalaciones y sus condiciones de uso.

### Criterios de aceptación

- **Dado** que existe un inmueble registrado en el catálogo, **cuando** el administrador modifica sus características o servicios, **entonces** el catálogo presenta la información actualizada y conserva la versión anterior en el historial.

- **Dado** que existe un espacio común registrado, **cuando** el administrador modifica sus características, servicios o normas de uso, **entonces** GRD puede consultar la versión vigente sin duplicar el espacio.

- **Dado** que el condominio tiene normas generales aplicables a sus instalaciones, **cuando** el administrador las actualiza, **entonces** el catálogo muestra las normas vigentes junto con las reglas específicas del espacio cuando correspondan.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Catálogo físico de GRC, permisos de GRB y consulta de espacios por GRD.

### Notas

Los servicios y normas generales del condominio deben ser parte del catálogo oficial de GRC.

---

## HU-C03: Gestionar registro de propiedad

**Caso de uso:** GRC-CU03
**Actor principal:** Administrador.
**Actor relacionado:** Propietario.

### Historia de usuario

**Como** administrador del condominio
**Quiero** registrar propietarios, copropiedades y traspasos de las unidades
**Para** mantener la titularidad vigente sin perder el historial de propiedad.

### Criterios de aceptación

- **Dado** que existe una unidad registrada y un propietario validado por GRB, **cuando** el administrador crea un registro de propiedad, **entonces** se guardan `propietarioId`, unidad, porcentaje y vigencia.

- **Dado** que una unidad tiene varios propietarios, **cuando** se registra la copropiedad, **entonces** cada propietario queda vinculado con su porcentaje y el total se valida según la regla acordada por el condominio.

- **Dado** que se realiza un traspaso, **cuando** se registra el nuevo titular, **entonces** se cierra la vigencia anterior, se crea la nueva vigencia y el historial conserva ambos registros.

- **Dado** que una persona cambia de residencia, **cuando** se actualiza su vínculo en GRB, **entonces** no se modifica su identidad ni se elimina su historial de titularidad en GRC.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Identidad de propietarios, permisos e información de residencia proporcionados por GRB.

### Notas

GRC mantiene la relación física y jurídica con la unidad; GRB mantiene la identidad de la persona.

---

## HU-C04: Consultar inmuebles y catálogo

**Caso de uso:** GRC-CU04
**Actor principal:** Residente.
**Actores relacionados:** Propietario, miembro de la directiva y GRD.

### Historia de usuario

**Como** residente del condominio
**Quiero** consultar las características, servicios, normas y estado vigente de los inmuebles y espacios comunes
**Para** identificar las instalaciones disponibles y sus condiciones de uso.

### Criterios de aceptación

- **Dado** que existen inmuebles o espacios comunes registrados, **cuando** consulto el catálogo, **entonces** puedo filtrarlos por tipo, edificio, características y estado vigente.

- **Dado** que selecciono una instalación, **cuando** consulto su detalle, **entonces** veo sus características, servicios, normas y estado físico sin datos obsoletos como información vigente.

- **Dado** que una instalación tiene una restricción física vigente, **cuando** consulto su detalle, **entonces** el sistema muestra el periodo y la condición de uso correspondiente.

- **Dado** que no existen instalaciones registradas, **cuando** consulto el catálogo, **entonces** el sistema informa que no existen elementos disponibles.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Catálogo de GRC, identidad y permisos de GRB.

### Notas

GRD puede consultar esta información para mostrar espacios comunes reservables.

---

## HU-C05: Agendar inmueble privativo

**Caso de uso:** GRC-CU05
**Actor principal:** Residente o propietario.
**Actores relacionados:** GRD, GRA y GRF.

### Historia de usuario

**Como** residente autorizado
**Quiero** agendar un inmueble privativo en un intervalo disponible
**Para** utilizarlo sin conflictos con otras agendas ni restricciones físicas.

### Criterios de aceptación

- **Dado** que el inmueble privativo existe y está habilitado, **cuando** solicito una agenda con fecha y hora de inicio y fin, **entonces** el sistema consulta sus restricciones físicas antes de continuar.

- **Dado** que existe otra agenda confirmada para el mismo inmueble y horario, **cuando** intento registrar una nueva agenda, **entonces** el sistema la rechaza y conserva la agenda existente.

- **Dado** que no existe traslape ni restricción física vigente, **cuando** registro la agenda, **entonces** se guarda el responsable, el inmueble, el intervalo y el estado de la agenda.

- **Dado** que la agenda genera un cobro, **cuando** se confirma la solicitud, **entonces** se solicita el cobro a GRA y la agenda queda pendiente del resultado correspondiente.

- **Dado** que la agenda cambia de estado, **cuando** corresponde informar al residente, **entonces** GRC solicita a GRF el aviso con el inmueble y el intervalo afectados.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Inmueble habilitado, identidad y permisos de GRB, restricciones físicas de GRC, cobro condicional de GRA y avisos de GRF.

### Notas

Las reservas de espacios comunes no se registran en GRC; corresponden a GRD.

---

## HU-C06: Cancelar o reprogramar agenda

**Caso de uso:** GRC-CU06
**Actor principal:** Residente o propietario.
**Actores relacionados:** GRA y GRF.

### Historia de usuario

**Como** responsable de una agenda
**Quiero** cancelarla o reprogramarla respetando las reglas del condominio
**Para** liberar o cambiar el intervalo sin afectar la integridad de las agendas.

### Criterios de aceptación

- **Dado** que tengo una agenda vigente y permiso para modificarla, **cuando** solicito su cancelación dentro del plazo permitido, **entonces** el sistema cambia su estado y libera el intervalo correspondiente.

- **Dado** que una agenda genera un cobro o depósito, **cuando** la cancelo, **entonces** el sistema consulta con GRA si corresponde devolución, retención o ningún movimiento.

- **Dado** que solicito reprogramar una agenda, **cuando** el sistema valida el nuevo intervalo, **entonces** vuelve a consultar restricciones físicas y evita cualquier traslape.

- **Dado** que la cancelación o reprogramación se completa, **cuando** existen destinatarios afectados, **entonces** GRC solicita a GRF el aviso correspondiente.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Agenda vigente, permisos de GRB, restricciones físicas, disponibilidad de GRD cuando corresponda y reglas de cobro de GRA.

### Notas

El plazo de cancelación, las penalizaciones y las devoluciones deben acordarse con GRA y GRD antes de implementar.

---

## HU-C07: Registrar reparación o evento fortuito

**Caso de uso:** GRC-CU07
**Actor principal:** Personal de mantenimiento.
**Actores relacionados:** Administrador, GRD y GRF.

### Historia de usuario

**Como** responsable de mantenimiento
**Quiero** registrar una reparación o un evento fortuito indicando su tipo, instalación y periodo afectado
**Para** impedir usos incompatibles y coordinar las acciones con los módulos afectados.

### Criterios de aceptación

- **Dado** que existe un inmueble o espacio común afectado, **cuando** registro una incidencia, **entonces** el sistema exige seleccionar el tipo `REPARACION` o `EVENTO_FORTUITO`, la instalación, la descripción y el responsable.

- **Dado** que la incidencia restringe el uso, **cuando** registro el intervalo de inicio y fin, **entonces** GRC expone la restricción para que GRD pueda calcular la disponibilidad.

- **Dado** que existen reservas dentro del intervalo afectado, **cuando** se registra la restricción, **entonces** el sistema identifica las reservas afectadas y permite a GRD aplicar su regla de cancelación o reprogramación.

- **Dado** que la incidencia afecta a residentes o reservas, **cuando** se confirma el registro, **entonces** GRC solicita a GRF un aviso con la instalación, el intervalo y la afectación.

- **Dado** que la incidencia no modifica el estado físico, **cuando** se registra, **entonces** queda documentada sin obligar un cambio de estado.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Identidad y permisos de GRB, consulta de reservas afectadas en GRD y distribución de avisos mediante GRF.

### Notas

El registro de la incidencia y el cambio de estado son operaciones relacionadas, pero no siempre ocurren juntas.

---

## HU-C08: Generar reporte de cambios

**Caso de uso:** GRC-CU08
**Actor principal:** Administrador.

### Historia de usuario

**Como** administrador del condominio
**Quiero** consultar los cambios registrados en inmuebles y espacios comunes
**Para** identificar su evolución y tomar decisiones de conservación y administración.

### Criterios de aceptación

- **Dado** que existen cambios registrados, **cuando** consulto el reporte, **entonces** puedo identificar la instalación, el tipo de cambio, el responsable y la fecha.

- **Dado** que existen muchos cambios, **cuando** filtro por fechas, edificio, instalación o tipo, **entonces** el sistema muestra únicamente los registros que corresponden a los filtros.

- **Dado** que consulto el reporte, **cuando** se muestran los resultados, **entonces** el sistema no modifica ni elimina el historial.

### Prioridad

Media.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Historial de cambios de GRC y permisos de administrador proporcionados por GRB.

### Notas

La exportación a PDF o Excel queda pendiente de confirmación del alcance académico.

---

## HU-C09: Consultar restricciones físicas

**Caso de uso:** GRC-CU09
**Actor principal:** Módulo de Reservas de Espacios Comunes (GRD).

### Historia de usuario

**Como** módulo GRD
**Quiero** consultar el estado físico y las restricciones de uso de un espacio
**Para** calcular su disponibilidad reservable sin permitir reservas incompatibles.

### Criterios de aceptación

- **Dado** que GRD consulta un espacio registrado en GRC, **cuando** solicita sus restricciones, **entonces** recibe el identificador, estado físico, intervalos afectados y motivo disponible.

- **Dado** que no existen restricciones vigentes, **cuando** GRD consulta el espacio, **entonces** recibe una respuesta que indica que puede continuar con sus propias reglas de disponibilidad.

- **Dado** que existe una restricción que cubre el intervalo solicitado, **cuando** GRD consulta el espacio, **entonces** recibe la condición de no disponibilidad y el intervalo afectado.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por los grupos C y D.

### Dependencias

Contrato `IRestriccionesFisicas`, identificadores compartidos y permisos de integración.

### Notas

GRC expone restricciones; GRD combina esa información con sus reservas y horarios.

---

## HU-C10: Solicitar avisos y recordatorios

**Caso de uso:** GRC-CU10
**Actor principal:** Sistema GRC.
**Actor relacionado:** Módulo de Comunicación (GRF).

### Historia de usuario

**Como** sistema GRC
**Quiero** solicitar avisos sobre reparaciones, eventos fortuitos y cambios de agenda
**Para** que GRF los distribuya a los destinatarios correspondientes.

### Criterios de aceptación

- **Dado** que una incidencia o cambio de agenda afecta a una persona o reserva, **cuando** GRC genera la solicitud, **entonces** incluye tipo de evento, instalación, intervalo, destinatarios y referencia del origen.

- **Dado** que la solicitud está dirigida a un condominio específico, **cuando** GRF la recibe, **entonces** puede validar la audiencia y devolver un resultado de aceptación o error.

- **Dado** que la misma incidencia genera una solicitud repetida, **cuando** GRC intenta enviarla nuevamente, **entonces** el sistema conserva un identificador de evento para evitar avisos duplicados.

- **Dado** que GRF acepta el canal, **cuando** devuelve el resultado, **entonces** GRC registra el resultado de entrega sin interpretar la aceptación como confirmación de lectura.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por los grupos C y F.

### Dependencias

Contrato `IComunicacion`, directorio de usuarios de GRB y reglas de audiencia de GRF.

### Notas

GRC decide qué evento debe comunicarse y cuándo; GRF gestiona destinatarios y entrega.

---

## HU-C11: Actualizar estado del inmueble

**Caso de uso:** GRC-CU11
**Actor principal:** Administrador.
**Actor relacionado:** Personal de mantenimiento.

### Historia de usuario

**Como** administrador del condominio
**Quiero** actualizar el estado físico o administrativo de un inmueble o espacio común
**Para** reflejar sus condiciones actuales aunque no exista una reparación registrada.

### Criterios de aceptación

- **Dado** que existe una instalación registrada, **cuando** el administrador actualiza su estado, **entonces** el sistema valida el valor permitido y lo marca como vigente.

- **Dado** que el cambio de estado es administrativo y no proviene de una incidencia, **cuando** el administrador lo registra, **entonces** el sistema permite el cambio sin exigir una reparación o evento fortuito.

- **Dado** que el nuevo estado afecta el uso, **cuando** se guarda el cambio, **entonces** se crea o actualiza la restricción física correspondiente y GRD puede consultarla.

- **Dado** que se cambia el estado, **cuando** la operación termina, **entonces** se registra el estado anterior, el nuevo estado, la fecha y el responsable en el historial.

### Prioridad

Alta.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Permisos de administrador de GRB, catálogo de GRC y contrato de restricciones con GRD.

### Notas

El estado físico no sustituye la disponibilidad reservable que calcula GRD.

---

## HU-C12: Mantener historial de cambios

**Caso de uso:** GRC-CU12
**Actor principal:** Sistema GRC.
**Actor consultor:** Administrador.

### Historia de usuario

**Como** sistema GRC
**Quiero** registrar de forma inmutable los cambios realizados sobre cada instalación
**Para** conservar trazabilidad de estados, propiedades, catálogo, restricciones y agendas.

### Criterios de aceptación

- **Dado** que se modifica una instalación o una relación de propiedad, **cuando** la operación se completa, **entonces** se registra la fecha, el responsable, el tipo, el valor anterior y el nuevo valor.

- **Dado** que un administrador consulta el historial, **cuando** selecciona una instalación, **entonces** ve los cambios en orden cronológico y no puede alterar los registros.

- **Dado** que una instalación no tiene cambios registrados, **cuando** se consulta su historial, **entonces** el sistema informa que no existen cambios.

### Prioridad

Media.

### Estimación

Pendiente de estimación por el Grupo C.

### Dependencias

Operaciones de GRC, identificador del actor y permisos de consulta de GRB.

### Notas

El historial es de solo lectura y no reemplaza los reportes filtrados de GRC-CU08.

---

## HU-C13: Registrar resultado del cobro de agenda

**Caso de uso:** GRC-CU13
**Actor principal:** Módulo de Pagos y Finanzas (GRA).

### Historia de usuario

**Como** módulo GRA
**Quiero** devolver a GRC el resultado del cobro asociado a una agenda
**Para** que GRC actualice el estado de la agenda sin procesar el pago por segunda vez.

### Criterios de aceptación

- **Dado** que una agenda requiere cobro, **cuando** GRA procesa la operación, **entonces** devuelve a GRC el identificador de agenda, estado, importe, moneda y referencia del resultado.

- **Dado** que GRC recibe un resultado aprobado, **cuando** valida que corresponde a la agenda y no fue procesado antes, **entonces** registra el resultado una sola vez y actualiza el estado correspondiente.

- **Dado** que el resultado es rechazado, devuelto o inválido, **cuando** GRC lo registra, **entonces** conserva la agenda y muestra el motivo sin crear un cobro duplicado.

- **Dado** que GRC recibe dos veces el mismo resultado, **cuando** procesa la segunda notificación, **entonces** no vuelve a cambiar el estado ni genera un segundo movimiento.

### Prioridad

Media.

### Estimación

Pendiente de estimación por los grupos C y A.

### Dependencias

Agenda de GRC, contrato de cobro de GRA, identificador de operación y control de idempotencia.

### Notas

GRA procesa el pago. GRC solo registra el resultado relacionado con la agenda.
