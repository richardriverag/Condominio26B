# GRC – Módulo de Gestión de Inmuebles

## HU-GRC-01 – Administrar inmuebles

**Caso de uso:** GRC-CU01

**Actor principal:** Administrador.


### Historia de usuario

Como administrador del condominio, quiero gestionar los inmuebles y mantener actualizado su estado para conocer cuáles pueden utilizarse y tomar decisiones sobre su disponibilidad.


### Criterios de aceptación


#### Escenario 1: Registrar un inmueble

- Dado que el administrador necesita incorporar un nuevo inmueble.
- Cuando registra su información y estado inicial.
- Entonces el inmueble queda registrado.
- Y su información está disponible para consulta.

#### Escenario 2: Actualizar el estado de un inmueble

- Dado que existe un inmueble registrado.
- Cuando el administrador modifica su estado.
- Entonces el inmueble refleja el nuevo estado.
- Y la información anterior deja de presentarse como vigente.

---

## HU-GRC-02 – Actualizar catálogo

**Caso de uso:** GRC-CU02

**Actor principal:** Administrador.


### Historia de usuario

Como administrador del condominio, quiero actualizar las características, servicios y normas de los inmuebles para proporcionar información confiable que permita a los habitantes tomar decisiones antes de realizar una reserva.


### Criterios de aceptación


#### Escenario 1: Actualizar las características de un inmueble

- Dado que existe un inmueble registrado en el catálogo.
- Cuando el administrador modifica sus características.
- Entonces el catálogo refleja la información actualizada.
- Y los habitantes pueden consultar dicha información.

#### Escenario 2: Actualizar los servicios y normas

- Dado que un inmueble tiene servicios y normas registrados.
- Cuando el administrador modifica esta información.
- Entonces el catálogo presenta los servicios y normas vigentes.

---

## HU-GRC-03 – Asignar propiedad

**Caso de uso:** GRC-CU03

**Actor principal:** Administrador.


### Historia de usuario

Como administrador del condominio, quiero asociar cada inmueble con su propietario correspondiente para identificar a quién pertenece y mantener un registro confiable de las propiedades del condominio.


### Criterios de aceptación


#### Escenario 1: Asignar un propietario a un inmueble

- Dado que existe un inmueble registrado.
- Y existe un propietario registrado.
- Cuando el administrador establece la relación de propiedad.
- Entonces el inmueble queda asociado al propietario correspondiente.

#### Escenario 2: Consultar la propiedad de un inmueble

- Dado que un inmueble tiene un propietario asignado.
- Cuando el administrador consulta su información de propiedad.
- Entonces puede identificar al propietario asociado.

#### Escenario 3: Asignar una propiedad a un propietario inexistente

- Dado que existe un inmueble registrado.
- Cuando el administrador intenta asociarlo con un propietario no registrado.
- Entonces el sistema informa que el propietario no existe.
- Y no establece la asociación.

---

## HU-GRC-04 – Consultar catálogo

**Caso de uso:** GRC-CU04

**Actor principal:** Habitante.


### Historia de usuario

Como habitante del condominio, quiero consultar y comparar las características de los inmuebles ofrecidos para identificar cuál se ajusta mejor a mis necesidades antes de realizar una reserva.


### Criterios de aceptación


#### Escenario 1: Consultar los inmuebles del catálogo

- Dado que existen inmuebles registrados en el catálogo.
- Cuando el habitante consulta el catálogo.
- Entonces puede conocer los inmuebles ofrecidos.

#### Escenario 2: Consultar las características de un inmueble

- Dado que existe un inmueble en el catálogo.
- Cuando el habitante consulta su información.
- Entonces puede conocer sus características, servicios y normas aplicables.

#### Escenario 3: Consultar un catálogo sin inmuebles

- Dado que no existen inmuebles registrados en el catálogo.
- Cuando el habitante consulta el catálogo.
- Entonces el sistema informa que no existen inmuebles registrados.

---

## HU-GRC-05 – Reservar inmueble

**Caso de uso:** GRC-CU05

**Actor principal:** Habitante.


### Historia de usuario

Como habitante del condominio, quiero reservar un inmueble disponible en el periodo que necesito para asegurar su uso y organizar mis actividades sin conflictos con otras reservas.


### Criterios de aceptación


#### Escenario 1: Reservar un inmueble disponible

- Dado que el inmueble está disponible durante el periodo solicitado.
- Cuando el habitante realiza la reserva.
- Entonces la reserva queda asociada al habitante y al inmueble.
- Y el periodo reservado deja de estar disponible.
- Y se genera el aviso correspondiente.

#### Escenario 2: Reservar un inmueble ocupado

- Dado que el inmueble tiene una reserva durante el periodo solicitado.
- Cuando el habitante intenta reservarlo en ese mismo periodo.
- Entonces el sistema informa que el inmueble no está disponible.
- Y no registra la nueva reserva.

#### Escenario 3: Reservar un inmueble en reparación

- Dado que un inmueble no está disponible debido a una reparación.
- Cuando el habitante intenta reservarlo durante el periodo afectado.
- Entonces el sistema informa que el inmueble no está disponible.
- Y no registra la reserva.

---

## HU-GRC-06 – Reprogramar agenda

**Caso de uso:** GRC-CU06

**Actor principal:** Habitante.


### Historia de usuario

Como habitante del condominio, quiero cambiar las fechas de una reserva existente según la disponibilidad del inmueble para adaptar mis planes cuando surjan imprevistos.


### Criterios de aceptación


#### Escenario 1: Reprogramar una reserva a un periodo disponible

- Dado que el habitante tiene una reserva registrada.
- Y el inmueble está disponible durante el nuevo periodo solicitado.
- Cuando el habitante reprograma la reserva.
- Entonces la reserva queda asociada al nuevo periodo.
- Y se libera el periodo reservado anteriormente.
- Y se genera un aviso sobre la reprogramación.

#### Escenario 2: Reprogramar una reserva a un periodo ocupado

- Dado que el habitante tiene una reserva registrada.
- Y el inmueble no está disponible durante el nuevo periodo solicitado.
- Cuando el habitante intenta reprogramar la reserva.
- Entonces el sistema informa que el nuevo periodo no está disponible.
- Y conserva la reserva original.

---

## HU-GRC-07 – Registrar reparación

**Caso de uso:** GRC-CU07

**Actor principal:** Personal de mantenimiento.


### Historia de usuario

Como responsable de mantenimiento, quiero registrar las reparaciones de los inmuebles y su afectación sobre el uso de estos para facilitar la coordinación de los trabajos y evitar que se utilicen inmuebles que no estén en condiciones adecuadas.


### Criterios de aceptación


#### Escenario 1: Registrar una reparación

- Dado que existe un inmueble que requiere una reparación.
- Cuando el responsable de mantenimiento registra la reparación.
- Entonces la reparación queda asociada al inmueble correspondiente.

#### Escenario 2: Registrar una reparación que afecta la disponibilidad

- Dado que un inmueble requiere una reparación que impide su uso.
- Cuando el responsable de mantenimiento registra la reparación.
- Entonces la disponibilidad del inmueble refleja el periodo afectado.

#### Escenario 3: Registrar una reparación que afecta una reserva

- Dado que un inmueble tiene una reserva registrada.
- Y requiere una reparación durante el periodo reservado.
- Cuando el responsable de mantenimiento registra la reparación.
- Entonces se genera un aviso dirigido al habitante afectado.
- Y el aviso identifica el inmueble y la reserva afectados.

---

## HU-GRC-08 – Reporte de cambios

**Caso de uso:** GRC-CU08

**Actor principal:** Administrador.


### Historia de usuario

Como administrador del condominio, quiero consultar los cambios que se han producido en los inmuebles a lo largo del tiempo para identificar cómo ha evolucionado su estado y tomar decisiones sobre su gestión y mantenimiento.


### Criterios de aceptación


#### Escenario 1: Consultar el reporte de cambios

- Dado que existen cambios registrados en los inmuebles.
- Cuando el administrador consulta el reporte de cambios.
- Entonces puede identificar los inmuebles afectados.
- Y los cambios registrados en cada uno de ellos.

#### Escenario 2: Consultar el historial de cambios de un inmueble

- Dado que un inmueble tiene cambios registrados.
- Cuando el administrador consulta su historial.
- Entonces puede identificar los cambios realizados.
- Y el orden cronológico en que ocurrieron.

#### Escenario 3: Consultar un inmueble sin cambios registrados

- Dado que un inmueble no tiene cambios registrados.
- Cuando el administrador consulta su historial.
- Entonces el sistema informa que no existen cambios registrados.

---

## HU-GRC-09 – Consultar disponibilidad

**Caso de uso:** GRC-CU09

**Usuario beneficiario:** Habitante.


### Historia de usuario

Como habitante del condominio, quiero conocer los periodos en los que un inmueble se encuentra disponible para elegir fechas de uso que no coincidan con reservas existentes o periodos de indisponibilidad.


### Criterios de aceptación


#### Escenario 1: Consultar un periodo disponible

- Dado que un inmueble no tiene reservas ni restricciones de uso durante un periodo.
- Cuando se consulta su disponibilidad para dicho periodo.
- Entonces el sistema indica que el inmueble está disponible.

#### Escenario 2: Consultar un periodo reservado

- Dado que un inmueble tiene una reserva registrada durante un periodo.
- Cuando se consulta su disponibilidad para dicho periodo.
- Entonces el sistema indica que el inmueble no está disponible.

#### Escenario 3: Consultar un periodo afectado por una reparación

- Dado que un inmueble no puede utilizarse durante un periodo de reparación.
- Cuando se consulta su disponibilidad para dicho periodo.
- Entonces el sistema indica que el inmueble no está disponible.

---

## HU-GRC-10 – Avisos y recordatorios

**Caso de uso:** GRC-CU10

**Usuario beneficiario:** Habitante.


### Historia de usuario

Como habitante del condominio, quiero recibir recordatorios sobre mis reservas y avisos acerca de cambios que afecten la disponibilidad de los inmuebles para anticiparme a imprevistos y reorganizar mis actividades oportunamente.


### Criterios de aceptación


#### Escenario 1: Recibir un aviso de reserva

- Dado que un habitante solicita la reserva de un inmueble disponible.
- Cuando la reserva se registra correctamente.
- Entonces el habitante recibe un aviso con el inmueble y el periodo reservado.

#### Escenario 2: Recibir un recordatorio de reserva

- Dado que el habitante tiene una reserva próxima.
- Cuando se cumple el momento establecido para enviar el recordatorio.
- Entonces el habitante recibe un recordatorio.
- Y puede identificar el inmueble y el periodo reservado.

#### Escenario 3: Recibir un aviso de reprogramación

- Dado que el habitante tiene una reserva registrada.
- Cuando la reserva se reprograma correctamente.
- Entonces el habitante recibe un aviso con el nuevo periodo reservado.

#### Escenario 4: Recibir un aviso por reparación

- Dado que el habitante tiene una reserva registrada.
- Cuando una reparación afecta la disponibilidad del inmueble reservado.
- Entonces el habitante recibe un aviso sobre la afectación.
- Y puede identificar la reserva comprometida.

---

## HU-GRC-13 – Pago de reserva

**Caso de uso:** GRC-CU13

**Usuario beneficiario:** Habitante.


### Historia de usuario

Como habitante del condominio, quiero efectuar el pago correspondiente a mi reserva cuando sea requerido para cumplir con la obligación económica asociada al uso del inmueble.


### Criterios de aceptación


#### Escenario 1: Realizar el pago de una reserva

- Dado que una reserva requiere un pago.
- Y el importe correspondiente está establecido.
- Cuando el habitante realiza el pago correctamente.
- Entonces el pago queda asociado a la reserva correspondiente.
- Y se registra mediante el módulo de pagos y finanzas.

#### Escenario 2: Realizar una reserva que no requiere pago

- Dado que el inmueble seleccionado no requiere un pago por su reserva.
- Cuando el habitante realiza la reserva.
- Entonces no se exige ningún pago asociado.

#### Escenario 3: Realizar un pago que no se completa

- Dado que una reserva requiere un pago.
- Cuando el habitante intenta realizarlo sin completarlo correctamente.
- Entonces el pago no se registra como efectuado.
- Y la obligación económica permanece pendiente.
