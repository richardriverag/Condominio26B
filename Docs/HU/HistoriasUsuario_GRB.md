# Historias de usuario de Gestión de Usuarios y Administradores

**Condominio26B · Grupo B · Diseño de Software**

Los actores, los casos de uso y sus relaciones se alinean con el diagrama del módulo de **Gestión de Usuarios y Administradores (GRB)** y con los acuerdos de integración del sistema Condominio26B. Bajo la generalización `Usuario` se contemplan estrictamente los siguientes actores:
- `Administrador del Sistema`
- `Residente` (actor unificado en los casos de uso), del cual hereda `Directiva`
- `Trabajador`, del cual heredan `Guardia` y `Personal de mantenimiento`

El alcance cubre el inicio de sesión, el cambio obligatorio de contraseña temporal, el restablecimiento de contraseña mediante código de verificación, el registro y administración de cuentas, la gestión de roles y permisos, la consulta de usuarios y la autogestión de datos personales, contacto de emergencia y preferencias de notificación. El módulo sirve como fuente oficial de identidades y permisos para los módulos de **Pagos**, **Inmuebles**, **Reservas**, **Check-in** y **Comunicación**, canalizando a través de este último los avisos de bienvenida y seguridad.

## Reglas compartidas

- **Identidad única e inmutable:** Cada persona se identifica de forma única en el condominio mediante su identificador de usuario, su número de cédula ecuatoriana (10 dígitos válidos) y su correo electrónico registrado; el sistema rechaza cualquier intento de duplicidad de cédula o correo.
- **Política de contraseñas:** Toda contraseña definitiva debe tener entre 8 y 16 caracteres e incluir al menos una letra mayúscula, una minúscula y un número. Al crearse una cuenta nueva, el usuario recibe una contraseña temporal en su correo que debe cambiar obligatoriamente en su primer inicio de sesión.
- **Estados y baja lógica:** Toda cuenta opera bajo los estados `Activo`, `Inactivo` o `Bloqueado`. No se permite la eliminación física de usuarios para preservar la integridad del historial en Pagos, Inmuebles, Reservas, Check-in y Comunicación; cuando un residente se muda o un trabajador deja el edificio, su cuenta se desactiva mediante baja lógica (`Inactivo`), revocando el acceso de inmediato.
- **Bloqueo temporal:** Tras 3 intentos fallidos consecutivos de inicio de sesión, la cuenta pasa a estado `Bloqueado` durante 15 minutos.
- **Audiencia de trabajadores y múltiples perfiles:** `Guardia` y `Personal de mantenimiento` heredan de `Trabajador` y conforman la audiencia de trabajadores del condominio. Una misma persona puede mantener varios perfiles vigentes de forma simultánea (por ejemplo, `Residente` y `Directiva`) vinculados a su condominio y, cuando corresponda, a su unidad validada en el módulo de Inmuebles. Todo cambio de rol o mudanza interna desactiva la asignación anterior y registra la nueva sin perder la identidad ni el historial previo.
- **Continuidad administrativa:** El sistema exige que exista en todo momento al menos un `Administrador del Sistema` en estado `Activo`.

---

### HU-B01: Iniciar sesión en el sistema

**Como** usuario registrado (Administrador del Sistema, Residente, Directiva o Trabajador —Guardia o Personal de mantenimiento—)  
**Quiero** iniciar sesión con mi correo electrónico y contraseña  
**Para** acceder de forma segura a las funciones autorizadas según mis perfiles y permisos en el condominio.

**Contexto**  
El sistema autentica a cada miembro del condominio antes de habilitar cualquier operación. El panel inicial y las opciones disponibles dependen de los perfiles activos del usuario. Si es su primer ingreso con una contraseña temporal, deberá establecer una contraseña definitiva antes de continuar.

**Criterios de aceptación**
- Dado que tengo una cuenta en estado `Activo` con contraseña definitiva, cuando ingreso mi correo electrónico registrado y mi contraseña correcta, entonces accedo al sistema y veo el panel principal correspondiente a mis perfiles vigentes.
- Dado que ingreso por primera vez con la contraseña temporal enviada a mi correo, cuando mis credenciales son validadas, entonces el sistema me solicita definir y confirmar una nueva contraseña (entre 8 y 16 caracteres, con al menos una mayúscula, una minúscula y un número) antes de habilitar mi panel principal.
- Dado que estoy en la pantalla de inicio de sesión, cuando ingreso un correo no registrado o una contraseña incorrecta, entonces el sistema deniega el acceso y veo el mensaje «Correo electrónico o contraseña incorrectos» sin revelar cuál de los dos datos falló.
- Dado que he fallado 3 intentos consecutivos de inicio de sesión, cuando intento autenticarme nuevamente dentro de los siguientes 15 minutos, entonces mi cuenta figura en estado `Bloqueado` temporalmente y veo el tiempo restante de espera en hora de Quito.
- Dado que mi cuenta se encuentra en estado `Inactivo`, cuando intento iniciar sesión con mis credenciales, entonces el sistema impide el ingreso y veo el mensaje «Cuenta desactivada. Comuníquese con la administración».

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-B03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `GRB-CU01`. Las políticas de bloqueo por intentos fallidos y mensajes genéricos de error siguen las recomendaciones de OWASP Authentication Cheat Sheet.

---

### HU-B02: Restablecer contraseña olvidada

**Como** usuario registrado (Administrador del Sistema, Residente, Directiva o Trabajador —Guardia o Personal de mantenimiento—)  
**Quiero** solicitar un código de verificación temporal a mi correo electrónico para restablecer mi contraseña  
**Para** recuperar el acceso a mi cuenta de forma autónoma y segura cuando olvide mi clave.

**Contexto**  
Cuando un usuario olvida su contraseña, el sistema envía a su correo registrado un código numérico de verificación de 6 dígitos con vigencia de 10 minutos en hora de Quito. Al completarse el cambio de clave, el sistema emite un aviso de seguridad tanto al correo electrónico como mediante notificación en la aplicación.

**Criterios de aceptación**
- Dado que olvidé mi contraseña, cuando ingreso mi correo electrónico en la opción de recuperación y envío la solicitud, entonces veo una confirmación genérica en pantalla y, si la cuenta está en estado `Activo`, recibo en mi correo un código numérico de 6 dígitos válido únicamente por 10 minutos.
- Dado que ingreso un código de verificación vigente dentro de los 10 minutos permitidos, cuando registro y confirmo una nueva contraseña de entre 8 y 16 caracteres (con al menos una mayúscula, una minúscula y un número), entonces el sistema actualiza mi clave, invalida el código utilizado, me envía una notificación de seguridad por correo electrónico y por la aplicación, y me permite iniciar sesión con la nueva contraseña.
- Dado que ingreso un código incorrecto, ya utilizado o que superó los 10 minutos de vigencia, cuando intento completar el restablecimiento, entonces el sistema rechaza la operación y me indica que debo solicitar un nuevo código.

**Prioridad**  
Alta

**Estimación**  
3 puntos de historia.

**Dependencias**  
HU-B03 (Registrar cuenta de usuario) y módulo de Comunicación.

**Notas**  
Caso de uso `GRB-CU02` con relación `<<include>>` hacia `GRF-CU08` (Notificar a los destinatarios). La respuesta neutra ante correos no registrados y los códigos de un solo uso con vigencia corta siguen las guías de NIST SP 800-63B.

---

### HU-B03: Registrar cuenta de usuario

**Como** Administrador del Sistema  
**Quiero** registrar nuevas cuentas ingresando los datos personales, el perfil inicial y la vinculación al condominio o unidad  
**Para** habilitar el acceso al sistema a residentes, miembros de directiva, trabajadores (guardias y personal de mantenimiento) y otros administradores.

**Contexto**  
Todo miembro del condominio es dado de alta por el Administrador del Sistema. Antes de guardar el registro, el sistema verifica que la cédula y el correo no estén duplicados y confirma que el condominio y la unidad existan y estén habilitados en el módulo de Inmuebles. Al finalizar, el nuevo usuario recibe en su correo una contraseña temporal que deberá cambiar en su primer ingreso.

**Criterios de aceptación**
- Dado que estoy autenticado como `Administrador del Sistema`, cuando completo el formulario con cédula ecuatoriana válida de 10 dígitos, nombres completos, correo electrónico único, teléfono de 10 dígitos, perfil inicial (`Residente`, `Directiva`, `Guardia`, `Personal de mantenimiento` o `Administrador del Sistema`) y el condominio (más la unidad validada en el módulo de Inmuebles cuando corresponda), entonces el sistema crea la cuenta en estado `Activo` y envía al correo registrado la bienvenida con una contraseña temporal de primer acceso.
- Dado que ya existe una cuenta con el mismo número de cédula o correo electrónico, cuando intento guardar el nuevo registro, entonces el sistema cancela la operación e indica qué dato ya se encuentra registrado.
- Dado que selecciono una unidad o condominio inexistente o inhabilitado en el módulo de Inmuebles, o dejo campos obligatorios vacíos o con formato inválido, cuando confirmo el formulario, entonces el sistema impide el guardado y resalta los campos con error.

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
Módulo de Inmuebles (validación de condominio y unidad) y módulo de Comunicación.

**Notas**  
Caso de uso `GRB-CU03` con relación `<<include>>` hacia la validación de inmueble en GRC y `GRF-CU08` (Notificar a los destinatarios). Genera la identidad oficial compartida con GRA, GRC, GRD, GRE y GRF.

---

### HU-B04: Actualizar datos y estado de cuenta de un usuario

**Como** Administrador del Sistema  
**Quiero** modificar los datos de contacto, actualizar la unidad asignada y activar o desactivar cuentas de usuario  
**Para** mantener actualizado el padrón del condominio y revocar el acceso cuando un residente se mude o un trabajador salga del edificio sin perder su historial.

**Contexto**  
Desde la gestión administrativa, el Administrador del Sistema actualiza información de contacto de terceros, registra cambios de unidad ante mudanzas internas y desactiva cuentas (baja lógica) cuando una persona deja de pertenecer al condominio, conservando intactos sus registros históricos.

**Criterios de aceptación**
- Dado que selecciono un usuario desde la gestión administrativa, cuando edito sus nombres, correo, teléfono o unidad asignada (validada en el módulo de Inmuebles y sin duplicar cédula ni correo) y confirmo, entonces el sistema guarda los cambios, conserva el historial de residencia previo y registra la fecha de última modificación.
- Dado que un residente se muda fuera del edificio o un trabajador concluye sus funciones, cuando cambio el estado de su cuenta de `Activo` a `Inactivo` y confirmo la acción, entonces el sistema aplica la baja lógica, revoca de inmediato su acceso y conserva intacto su historial en Pagos, Inmuebles, Reservas, Check-in y Comunicación.
- Dado que una cuenta se encuentra en estado `Inactivo` o `Bloqueado`, cuando la reactivo o desbloqueo como `Administrador del Sistema`, entonces su estado vuelve a `Activo`, se reinician los intentos fallidos y el usuario puede volver a iniciar sesión.

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-B03 (Registrar cuenta de usuario) y módulo de Inmuebles (validación de unidad en caso de cambio de residencia).

**Notas**  
Caso de uso `GRB-CU04` con extensión `GRB-CU08` (`<<extend>>`). La baja lógica preserva la trazabilidad con GRA, GRC, GRD, GRE y GRF.

---

### HU-B05: Asignar y modificar roles, perfiles y permisos de usuario

**Como** Administrador del Sistema  
**Quiero** asignar o modificar uno o varios perfiles y los permisos de acceso por operación, módulo y condominio  
**Para** asegurar que cada integrante tenga únicamente los privilegios acordes a su función sin perder su identidad ni su historial.

**Contexto**  
El Administrador del Sistema gestiona el control de acceso basado en roles y permisos. Permite combinar perfiles en una misma persona (por ejemplo, un `Residente` que es elegido miembro de la `Directiva`) y definir permisos específicos por operación, módulo y condominio.

**Criterios de aceptación**
- Dado que estoy autenticado como `Administrador del Sistema`, cuando asigno o modifico los perfiles de un usuario activo (`Administrador del Sistema`, `Residente`, `Directiva`, `Guardia` o `Personal de mantenimiento`) o sus permisos específicos por operación, módulo y condominio, entonces el sistema actualiza las asignaciones vigentes sin alterar la identidad ni el historial del usuario y aplica los nuevos privilegios.
- Dado que un `Residente` es designado miembro de la `Directiva`, cuando le asigno ese perfil junto con su cargo y periodo de vigencia, entonces conserva su perfil de residente y adquiere los permisos correspondientes para consultar el padrón y convocar asambleas.
- Dado que existe únicamente un usuario con rol `Administrador del Sistema` en estado `Activo`, cuando intento retirar su rol o desactivar su cuenta, entonces el sistema bloquea la operación y muestra el mensaje «Debe existir al menos un Administrador del Sistema activo».

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-B03 (Registrar cuenta de usuario) y HU-B04 (Actualizar datos y estado de cuenta de un usuario).

**Notas**  
Caso de uso `GRB-CU04` con extensiones `GRB-CU06` (`actualizarRolDeUsuario`) y `GRB-CU07` (`actualizarPermisos`). Implementa el estándar NIST RBAC y respalda la validación de permisos para GRA, GRC, GRD, GRE y GRF.

---

### HU-B06: Consultar y filtrar usuarios del condominio

**Como** Administrador del Sistema, Directiva o Guardia  
**Quiero** buscar y filtrar usuarios por nombre, cédula, perfil, estado, condominio o unidad  
**Para** verificar la identidad, vigencia y pertenencia de residentes o trabajadores según las atribuciones de mi rol.

**Contexto**  
El `Administrador del Sistema` consulta el padrón completo para la gestión del condominio; el `Guardia` (subtipo de `Trabajador`) verifica residentes activos por unidad desde garita para autorizar visitas o consultar el contacto de emergencia en caso de incidente; y la `Directiva` (subtipo de `Residente`) consulta el padrón de residentes activos para convocatorias y control de asambleas.

**Criterios de aceptación**
- Dado que estoy autenticado como `Administrador del Sistema`, cuando busco por nombre o cédula o filtro por perfil (`Residente`, `Directiva`, `Guardia`, `Personal de mantenimiento`, `Administrador del Sistema`), estado, condominio o unidad, entonces veo las coincidencias con cédula, nombres completos, correo, teléfono, contacto de emergencia, perfiles vigentes, unidad/condominio y estado.
- Dado que estoy autenticado como `Guardia` y busco residentes por nombre o unidad para validar un ingreso o atender una emergencia, cuando se muestran los resultados, entonces veo únicamente nombre completo, unidad, estado (`Activo` o `Inactivo`), teléfono básico y contacto de emergencia, sin acceso a permisos internos ni configuración administrativa.
- Dado que estoy autenticado como miembro de la `Directiva`, cuando consulto el padrón de mi condominio, entonces veo el listado de residentes activos con su unidad y estado de vigencia para gestión de asambleas, sin acceso a edición de cuentas ni configuración de permisos.
- Dado que ingreso un criterio de búsqueda sin coincidencias, cuando ejecuto la consulta, entonces veo una lista vacía con el mensaje «No se encontraron usuarios con los criterios ingresados».

**Prioridad**  
Media

**Estimación**  
3 puntos de historia.

**Dependencias**  
HU-B03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `GRB-CU05`. Aplica el principio de mínimo privilegio y sustenta las consultas de residentes por unidad y de residentes y trabajadores activos (`Guardia` y `Personal de mantenimiento`) por condominio requeridas por GRA, GRC, GRD, GRE y GRF.

---

### HU-B07: Actualizar datos personales, contacto de emergencia y preferencias de notificación

**Como** usuario registrado (Administrador del Sistema, Residente, Directiva o Trabajador —Guardia o Personal de mantenimiento—)  
**Quiero** actualizar mi teléfono, mi contacto de emergencia, mis canales de aviso y mi horario de silencio  
**Para** mantener mi información personal al día y controlar en qué horarios y por qué medios recibo los comunicados del condominio.

**Contexto**  
Cualquier usuario autenticado puede gestionar directamente su número de teléfono, los datos de su contacto de emergencia (nombre y teléfono) y sus preferencias de notificación (activar o desactivar avisos en la aplicación y por correo, así como configurar una franja de horario de silencio para comunicados generales o avisos de asambleas). Esta configuración es consultada por el módulo de Comunicación antes de enviar avisos.

**Criterios de aceptación**
- Dado que estoy autenticado con una cuenta en estado `Activo`, cuando accedo a mi perfil y actualizo mi teléfono (10 dígitos válidos) o los datos de mi contacto de emergencia (nombre y teléfono de 10 dígitos válidos), entonces el sistema guarda los cambios de inmediato y muestra una confirmación.
- Dado que estoy en la sección de preferencias de notificación, cuando activo o desactivo los canales disponibles (notificaciones en la aplicación y correo electrónico) o configuro una franja de horario de silencio (hora de inicio y hora de fin), entonces el sistema guarda mi preferencia para aplicarla a los comunicados generales y avisos de asambleas.
- Dado que estoy visualizando mi perfil, cuando reviso mis datos, entonces la cédula, los perfiles asignados, la unidad y el estado de cuenta se muestran en modo de solo lectura y no pueden ser modificados por cuenta propia.
- Dado que ingreso un teléfono personal o de emergencia con formato inválido, o una franja de horario de silencio inconsistente, cuando intento guardar, entonces el sistema impide la actualización y señala el campo con error.

**Prioridad**  
Media

**Estimación**  
3 puntos de historia.

**Dependencias**  
HU-B01 (Iniciar sesión en el sistema) y HU-B03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `GRB-CU08`. Cubre la gestión de perfil, contacto de emergencia y preferencias personales en coordinación con el módulo de Comunicación (GRF).