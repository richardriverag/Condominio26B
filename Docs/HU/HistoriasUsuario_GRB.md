# Historias de usuario de Gestión de Usuarios y Administradores

**Condominio26B · Grupo B · Diseño de Software**

Los actores, los casos de uso y sus relaciones se alinean con el diagrama del módulo de **Gestión de Usuarios y Administradores (GRB)** y con los acuerdos de integración del sistema **Condominio26B** (aplicación de escritorio en Java 25 · Swing y backend en Java 25 · Spring Boot). En lugar de utilizar una jerarquía rígida de herencia para clasificar a los usuarios, el módulo gestiona una entidad central `Usuario` que adquiere sus responsabilidades mediante **composición de perfiles y roles** (`AsignacionPerfil` → `Rol` → `Permiso`), cubriendo los perfiles base (`Administrador del Sistema`, `Residente`, `Directiva`, `Guardia` y `Personal de mantenimiento`) y permitiendo crear nuevos roles sin modificar la estructura del sistema.

El alcance cubre el inicio de sesión, la creación obligatoria de contraseña definitiva y preguntas de seguridad en el primer ingreso, el restablecimiento local de contraseña mediante preguntas de seguridad, el registro y administración de cuentas para un **único condominio con X unidades**, la creación y asignación dinámica de roles y permisos, la consulta filtrada de usuarios y la autogestión de datos personales y seguridad. El módulo sirve como fuente oficial de identidades y permisos (`IAutenticacion`, `IControlAcceso`) para los módulos de **Pagos (GRA)**, **Inmuebles (GRC)**, **Reservas (GRD)**, **Check-in (GRE)** y **Comunicación (GRF)**, canalizando a través de este último los avisos internos del sistema.

## Reglas compartidas

- **Identidad única e inmutable:** Cada persona se identifica de forma única en el condominio mediante su identificador de usuario (`id`), su número de cédula ecuatoriana (10 dígitos válidos) y su correo electrónico registrado; el sistema rechaza cualquier intento de duplicidad de cédula o correo.
- **Política de contraseñas y primer ingreso:** Toda contraseña definitiva debe tener entre 8 y 16 caracteres e incluir al menos una letra mayúscula, una minúscula y un número. Al crearse una cuenta nueva, queda marcada con contraseña inicial pendiente (`claveInicialPendiente`); en su primer inicio de sesión, el usuario debe definir su contraseña definitiva y registrar sus preguntas de seguridad locales antes de acceder al panel principal.
- **Recuperación local sin servicios externos:** El restablecimiento de contraseña olvidada se realiza de forma 100 % local en dos pasos mediante la validación del correo registrado, la cédula y las respuestas a las preguntas de seguridad configuradas por el usuario, sin depender de servidores de correo ni pasarelas SMS externas.
- **Estados y baja lógica:** Toda cuenta opera bajo los estados `Activo`, `Inactivo` o `Bloqueado`. No se permite la eliminación física de usuarios para preservar la integridad del historial en Pagos, Inmuebles, Reservas, Check-in y Comunicación; cuando un residente se muda fuera del condominio o un trabajador concluye sus funciones, su cuenta se desactiva mediante baja lógica (`Inactivo`), revocando de inmediato sus sesiones activas (`Sesion`).
- **Bloqueo temporal:** Tras 3 intentos fallidos consecutivos de inicio de sesión, la cuenta pasa a estado `Bloqueado` durante 15 minutos.
- **Composición de roles, múltiples perfiles e historial:** Una misma persona puede mantener varios perfiles vigentes de forma simultánea (`AsignacionPerfil`, por ejemplo, `Residente` y `Directiva`) asociados a un `Rol` con sus respectivos `Permiso` y, cuando corresponda, vinculados a su unidad (`Residencia`) validada en el módulo de Inmuebles (`GRC`). Todo cambio de perfil o mudanza interna finaliza la asignación anterior (`hasta`) y registra la nueva sin perder la identidad ni el historial previo.
- **Continuidad administrativa:** El sistema exige que exista en todo momento al menos un usuario con rol `Administrador del Sistema` en estado `Activo`.

---

### HU-B01: Iniciar sesión y configurar clave inicial en el sistema

**Como** usuario registrado del condominio  
**Quiero** iniciar sesión con mi correo electrónico y contraseña, o definir mi clave y preguntas de seguridad si es mi primer ingreso  
**Para** acceder de forma segura a las funciones autorizadas en la aplicación de escritorio según mis perfiles y permisos vigentes.

**Contexto**  
El sistema autentica a cada miembro del condominio antes de habilitar cualquier operación. El panel inicial y las opciones disponibles dependen de los perfiles activos del usuario (`AsignacionPerfil`). Si es su primer ingreso (`claveInicialPendiente`), deberá crear su contraseña definitiva y registrar sus preguntas de seguridad locales en ese mismo momento antes de continuar.

**Criterios de aceptación**
- Dado que tengo una cuenta en estado `Activo` con contraseña definitiva configurada, cuando ingreso mi correo electrónico registrado y mi contraseña correcta, entonces accedo al sistema y veo el panel principal correspondiente a mis perfiles vigentes.
- Dado que ingreso por primera vez con una cuenta recién creada (`claveInicialPendiente`), cuando ingreso mi correo electrónico registrado, entonces el sistema me solicita definir y confirmar mi contraseña definitiva (entre 8 y 16 caracteres, con al menos una mayúscula, una minúscula y un número) junto con mis preguntas de seguridad locales antes de habilitar mi panel principal.
- Dado que estoy en la pantalla de inicio de sesión, cuando ingreso un correo no registrado o una contraseña incorrecta, entonces el sistema deniega el acceso y veo el mensaje «Correo electrónico o contraseña incorrectos» sin revelar cuál de los dos datos falló.
- Dado que he fallado 3 intentos consecutivos de inicio de sesión, cuando intento autenticarme nuevamente dentro de los siguientes 15 minutos, entonces mi cuenta figura en estado `Bloqueado` temporalmente y veo el tiempo restante de espera en hora de Quito.
- Dado que mi cuenta se encuentra en estado `Inactivo`, cuando intento iniciar sesión, entonces el sistema impide el ingreso y veo el mensaje «Cuenta desactivada. Comuníquese con la administración».

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-B03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `GRB-CU01` implementado por `ControlSesion` (`IAutenticacion`). Las políticas de bloqueo por intentos fallidos y mensajes genéricos de error siguen las recomendaciones de OWASP Authentication Cheat Sheet.

---

### HU-B02: Restablecer contraseña olvidada mediante validación local

**Como** usuario registrado del condominio  
**Quiero** validar mi identidad mediante mi correo, cédula y preguntas de seguridad locales para establecer una nueva contraseña  
**Para** recuperar el acceso a mi cuenta de forma autónoma y sin depender de servicios externos cuando olvide mi clave.

**Contexto**  
Cuando un usuario olvida su contraseña, el sistema ejecuta un flujo local de dos pasos: primero verifica su correo electrónico, número de cédula y las respuestas a sus preguntas de seguridad (`PreguntaSeguridad`); una vez validadas, le permite definir y confirmar una nueva contraseña definitiva y emite un aviso interno de seguridad.

**Criterios de aceptación**
- Dado que olvidé mi contraseña, cuando ingreso mi correo electrónico, mi cédula y las respuestas correctas a mis preguntas de seguridad en el Paso 1, entonces el sistema valida mi identidad localmente y habilita el Paso 2 para registrar una nueva contraseña.
- Dado que superé la validación del Paso 1, cuando registro y confirmo una nueva contraseña de entre 8 y 16 caracteres (con al menos una mayúscula, una minúscula y un número), entonces el sistema actualiza mi credencial, emite una notificación interna de seguridad mediante el módulo de Comunicación y me permite iniciar sesión con la nueva contraseña.
- Dado que ingreso un correo no registrado, una cuenta en estado `Inactivo`, una cédula que no coincide o respuestas incorrectas a las preguntas de seguridad, cuando intento avanzar al Paso 2, entonces el sistema rechaza la validación y muestra un mensaje de error sin comprometer la seguridad de la cuenta.

**Prioridad**  
Alta

**Estimación**  
3 puntos de historia.

**Dependencias**  
HU-B01 (Iniciar sesión y configurar clave inicial) y HU-B03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `GRB-CU02` gestionado por `ControlSesion` (`validarPreguntas` y `restablecerClave`). Sustituye tokens externos por validación criptográfica local de respuestas (`respuestaHash`).

---

### HU-B03: Registrar cuenta de usuario

**Como** Administrador del Sistema  
**Quiero** registrar nuevas cuentas ingresando los datos personales, el perfil inicial y la unidad del condominio cuando corresponda  
**Para** habilitar el acceso al sistema a residentes, miembros de directiva, personal operativo y otros administradores.

**Contexto**  
Todo miembro del condominio es dado de alta por el Administrador del Sistema. Antes de guardar el registro, el sistema verifica que la cédula y el correo no estén duplicados y confirma que la unidad exista y esté habilitada en el módulo de Inmuebles (`GRC`). La cuenta se crea en estado `Activo` con contraseña inicial pendiente para que el usuario la defina en su primer ingreso, y se notifica internamente mediante el módulo de Comunicación (`GRF`).

**Criterios de aceptación**
- Dado que estoy autenticado como `Administrador del Sistema`, cuando completo el formulario con cédula ecuatoriana válida de 10 dígitos, nombres completos, correo electrónico único, teléfono de 10 dígitos, perfil inicial (`AsignacionPerfil` vinculado a un `Rol` existente) y la unidad validada en el módulo de Inmuebles cuando corresponda, entonces el sistema crea la cuenta en estado `Activo` con `claveInicialPendiente` y envía el aviso interno de bienvenida.
- Dado que ya existe una cuenta con el mismo número de cédula o correo electrónico, cuando intento guardar el nuevo registro, entonces el sistema cancela la operación e indica qué dato ya se encuentra registrado.
- Dado que selecciono una unidad inexistente o inhabilitada en el módulo de Inmuebles, o dejo campos obligatorios vacíos o con formato inválido, cuando confirmo el formulario, entonces el sistema impide el guardado y resalta los campos con error.

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
Módulo de Inmuebles (`IInmuebles`) y módulo de Comunicación (`IComunicacion`).

**Notas**  
Caso de uso `GRB-CU03` gestionado por `ControlUsuarios`. Genera la identidad oficial compartida con GRA, GRC, GRD, GRE y GRF.

---

### HU-B04: Actualizar datos y estado de cuenta de un usuario

**Como** Administrador del Sistema  
**Quiero** modificar los datos de contacto, actualizar la unidad asignada y activar o desactivar cuentas de usuario  
**Para** mantener actualizada la información de los integrantes del condominio y revocar el acceso cuando alguien deje el edificio sin perder su historial.

**Contexto**  
Desde la gestión administrativa, el Administrador del Sistema actualiza información de contacto, registra cambios de unidad ante mudanzas internas y desactiva cuentas (baja lógica) cuando una persona deja de pertenecer al condominio, conservando intactos sus registros históricos.

**Criterios de aceptación**
- Dado que selecciono un usuario desde la gestión administrativa, cuando edito sus nombres, correo, teléfono o unidad asignada (validada en el módulo de Inmuebles y sin duplicar cédula ni correo) y confirmo, entonces el sistema guarda los cambios, cierra la vigencia de la residencia anterior y registra la nueva conservando el historial.
- Dado que un residente se muda fuera del condominio o un trabajador concluye sus funciones, cuando cambio el estado de su cuenta de `Activo` a `Inactivo` y confirmo la acción, entonces el sistema aplica la baja lógica, revoca de inmediato sus sesiones activas y conserva intacto su historial en Pagos, Inmuebles, Reservas, Check-in y Comunicación.
- Dado que una cuenta se encuentra en estado `Inactivo` o `Bloqueado`, cuando la reactivo o desbloqueo como `Administrador del Sistema`, entonces su estado vuelve a `Activo`, se reinician los intentos fallidos y el usuario puede volver a iniciar sesión.

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-B03 (Registrar cuenta de usuario) y módulo de Inmuebles (`IInmuebles`).

**Notas**  
Caso de uso `GRB-CU04` gestionado por `ControlUsuarios` en coordinación con `IAutenticacion.revocarSesiones` para invalidar sesiones al aplicar bajas lógicas.

---

### HU-B05: Crear roles y asignar o modificar perfiles y permisos de usuario

**Como** Administrador del Sistema  
**Quiero** crear roles personalizados, configurar sus permisos por operación y módulo, y asignar o finalizar uno o varios perfiles a los usuarios  
**Para** gestionar de forma flexible los privilegios de cada integrante del condominio sin alterar su identidad ni su historial.

**Contexto**  
El Administrador del Sistema gestiona el control de acceso basado en composición (`AsignacionPerfil` → `Rol` → `Permiso`) a través de `ControlRoles`. Esto permite crear nuevos roles operativos sin modificar el código del sistema, ajustar sus permisos granulares y combinar múltiples perfiles vigentes en una misma persona (por ejemplo, un `Residente` que además es elegido miembro de la `Directiva`).

**Criterios de aceptación**
- Dado que estoy autenticado como `Administrador del Sistema`, cuando creo un nuevo `Rol` con un nombre único y le asocio un conjunto de `Permiso` por operación y módulo (o modifico los permisos de un rol existente), entonces el sistema guarda la configuración y aplica los privilegios a todos los usuarios que tengan asignado dicho rol.
- Dado que selecciono un usuario activo, cuando le asigno uno o varios perfiles (`AsignacionPerfil`) indicando el `Rol`, la fecha de inicio (`desde`) y el detalle correspondiente (como cargo de directiva, turno o especialidad), entonces el sistema registra las asignaciones vigentes sin alterar su identidad ni sus perfiles previos.
- Dado que un `Residente` es designado miembro de la `Directiva`, cuando le asigno el perfil de `Directiva` junto con su cargo y periodo de vigencia, entonces conserva su perfil vigente de `Residente` y adquiere simultáneamente los permisos administrativos de directiva.
- Dado que finalizo la vigencia de un perfil asignado (`finalizarPerfil`), cuando