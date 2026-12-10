# GRC – Módulo de Gestión de Inmuebles

Actualización de historias de usuario – GRC

HU-GRC-01 – Administrar inmuebles

Caso de uso: GRC-CU01

Actor principal: Administrador.

Historia de usuario

Como administrador del condominio, quiero gestionar los inmuebles y espacios comunes, incluyendo su registro y estado actual, para mantener un control de las instalaciones y determinar cuáles se encuentran en condiciones de ser utilizadas.

Criterios de aceptación

Escenario 1: Registrar un inmueble

- Dado que el administrador dispone de la información de un nuevo inmueble.
- Cuando registra sus características y estado inicial.
- Entonces el inmueble queda registrado.
- Y su información está disponible para consulta.

Escenario 2: Registrar un espacio común

- Dado que el condominio dispone de un espacio común que aún no se encuentra registrado.
- Cuando el administrador registra su identificación, tipo, características y estado inicial.
- Entonces el espacio común queda registrado en el módulo de Gestión de Inmuebles.

Escenario 3: Actualizar el estado de un inmueble o espacio común

- Dado que existe un inmueble o espacio común registrado.
- Cuando el administrador modifica su estado.
- Entonces el inmueble o espacio común refleja el nuevo estado.
- Y la información anterior deja de presentarse como vigente.

Escenario 4: Compartir la información de un espacio común con GRD

- Dado que existe un espacio común registrado en GRC.
- Cuando el módulo de Reservas de Espacios Comunes consulta su información.
- Entonces obtiene la identificación, características y estado vigente del espacio.
- Y no se requiere registrar nuevamente el mismo espacio en GRD.

---

HU-GRC-02 – Actualizar catálogo

Caso de uso: GRC-CU02

Actor principal: Administrador.

Historia de usuario

Como administrador del condominio, quiero mantener actualizadas las características, servicios y normas de los inmuebles y espacios comunes para proporcionar información confiable que permita a los residentes conocer las instalaciones y sus condiciones de uso.

Criterios de aceptación

Escenario 1: Actualizar las características de un inmueble

- Dado que existe un inmueble registrado en el catálogo.
- Cuando el administrador modifica sus características.
- Entonces el catálogo presenta la información actualizada.

Escenario 2: Actualizar las características de un espacio común

- Dado que existe un espacio común registrado en el catálogo.
- Cuando el administrador modifica sus características.
- Entonces el catálogo refleja las características actualizadas del espacio correspondiente.

Escenario 3: Actualizar los servicios y normas

- Dado que un inmueble o espacio común tiene servicios y normas registrados.
- Cuando el administrador modifica esta información.
- Entonces el catálogo presenta los servicios y normas vigentes.

---

HU-GRC-04 – Consultar catálogo

Caso de uso: GRC-CU04

Actor principal: Residente.

Historia de usuario

Como residente del condominio, quiero conocer las características, servicios y condiciones de uso de los inmuebles y espacios comunes para identificar las instalaciones que mejor se ajustan a mis necesidades.

Criterios de aceptación

Escenario 1: Consultar el catálogo

- Dado que existen inmuebles y espacios comunes registrados.
- Cuando el residente consulta el catálogo.
- Entonces puede identificar las instalaciones ofrecidas por el condominio.

Escenario 2: Consultar la información de un inmueble

- Dado que existe un inmueble registrado en el catálogo.
- Cuando el residente consulta su información.
- Entonces puede conocer sus características, servicios y normas aplicables.

Escenario 3: Consultar la información de un espacio común

- Dado que existe un espacio común registrado en el catálogo.
- Cuando el residente consulta su información.
- Entonces puede conocer sus características y condiciones de uso.

Escenario 4: Consultar un catálogo vacío

- Dado que no existen inmuebles ni espacios comunes registrados en el catálogo.
- Cuando el residente consulta el catálogo.
- Entonces el sistema informa que no existen instalaciones registradas.

---

HU-GRC-07 – Registrar reparación

Caso de uso: GRC-CU07

Actor principal: Personal de mantenimiento.

Historia de usuario

Como responsable de mantenimiento, quiero registrar las reparaciones de los inmuebles y espacios comunes para facilitar la coordinación de los trabajos y evitar que las instalaciones sean utilizadas cuando no se encuentren en condiciones adecuadas.

Criterios de aceptación

Escenario 1: Registrar una reparación

- Dado que existe un inmueble o espacio común que requiere una reparación.
- Cuando el responsable de mantenimiento registra la reparación.
- Entonces la reparación queda asociada a la instalación correspondiente.

Escenario 2: Registrar una reparación que impide el uso de un inmueble

- Dado que un inmueble requiere una reparación que impide su utilización.
- Cuando el responsable de mantenimiento registra la reparación y el periodo afectado.
- Entonces la disponibilidad del inmueble refleja la restricción de uso.

Escenario 3: Registrar una reparación que impide el uso de un espacio común

- Dado que un espacio común requiere una reparación que impide su utilización.
- Cuando el responsable de mantenimiento registra la reparación y el periodo afectado.
- Entonces la información del espacio común refleja la restricción de uso.
- Y GRD puede consultar el periodo afectado al gestionar las reservas.

Escenario 4: Registrar una reparación que afecta una reserva de inmueble

- Dado que un inmueble tiene una reserva registrada.
- Y requiere una reparación durante el periodo reservado.
- Cuando el responsable de mantenimiento registra la reparación.
- Entonces se genera un aviso dirigido al residente afectado.
- Y el aviso identifica el inmueble y la reserva afectados.

---

HU-GRC-08 – Reporte de cambios

Caso de uso: GRC-CU08

Actor principal: Administrador.

Historia de usuario

Como administrador del condominio, quiero conocer los cambios registrados en los inmuebles y espacios comunes para identificar la evolución de su estado y tomar decisiones relacionadas con su conservación, mantenimiento y administración.

Criterios de aceptación

Escenario 1: Consultar el reporte de cambios

- Dado que existen cambios registrados en los inmuebles o espacios comunes.
- Cuando el administrador consulta el reporte de cambios.
- Entonces puede identificar las instalaciones afectadas.
- Y los cambios registrados en cada una de ellas.

Escenario 2: Consultar el historial de una instalación

- Dado que un inmueble o espacio común tiene cambios registrados.
- Cuando el administrador consulta su historial.
- Entonces puede identificar los cambios realizados.
- Y el orden cronológico en que ocurrieron.

Escenario 3: Consultar una instalación sin cambios registrados

- Dado que un inmueble o espacio común no tiene cambios registrados.
- Cuando el administrador consulta su historial.
- Entonces el sistema informa que no existen cambios registrados.