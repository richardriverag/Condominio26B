# Historias de usuario de Gestión de Usuarios y Administradores

**Condominio26B · Grupo B · Diseño de Software**

Los actores, los casos de uso y sus relaciones se toman estrictamente del diagrama del módulo GRB, contemplando los roles Administrador, Guardia y Residente bajo la generalización de Usuario. El alcance cubre el inicio de sesión, el restablecimiento de contraseña, el registro de cuentas, la actualización de datos personales, roles y permisos, y la consulta de usuarios, manteniendo la interoperabilidad con los módulos GRA (Pagos), GRC (Inmuebles), GRD (Reservas), GRE (Check-in) y GRF (Comunicación). Para la entrega académica, el envío de correos electrónicos (credenciales iniciales y enlaces de recuperación) opera mediante un servicio de correo simulado o de prueba, mientras que la integración con un proveedor SMTP productivo corresponde a una implementación posterior.

## Reglas compartidas propuestas

Cada cuenta de usuario se identifica de forma única mediante su número de cédula ecuatoriana (10 dígitos válidos) y su correo electrónico registrado; el sistema rechaza cualquier intento de duplicidad. Toda cuenta opera bajo los estados «Activo», «Inactivo» o «Bloqueado». No se permite la eliminación física de registros de usuario para preservar la integridad referencial del historial de pagos, propiedades, reservas y bitácoras de ingreso; en su lugar, se aplica baja lógica cambiando su estado a «Inactivo», lo que revoca inmediatamente el acceso al sistema. Las contraseñas se almacenan cifradas mediante funciones hash seguras (como bcrypt o Argon2) y deben tener entre 8 y 16 caracteres, incluyendo al menos una letra mayúscula, una minúscula y un número. Tras 3 intentos fallidos consecutivos de inicio de sesión, la cuenta pasa temporalmente a estado «Bloqueado» durante 15 minutos en hora de Quito. El sistema exige que exista en todo momento al menos un usuario con rol «Administrador» en estado «Activo».

---

### HU-01: Iniciar sesión en el sistema

**Como** usuario registrado (Administrador, Guardia o Residente)  
**Quiero** iniciar sesión con mi correo electrónico y contraseña  
**Para** acceder de forma segura a los módulos autorizados según mi rol en el condominio.

**Contexto**  
El sistema autentica la identidad de cada miembro del condominio antes de habilitar cualquier operación. El panel inicial y las opciones visibles dependen del rol asignado en el control de acceso.

**Criterios de aceptación**
- Dado que tengo una cuenta en estado «Activo», cuando ingreso mi correo electrónico registrado y mi contraseña correcta, entonces accedo al sistema y veo el panel principal correspondiente a mi rol.
- Dado que estoy en la pantalla de inicio de sesión, cuando ingreso un correo no registrado o una contraseña incorrecta, entonces el sistema deniega el acceso y veo el mensaje «Correo electrónico o contraseña incorrectos» sin revelar cuál de los dos datos falló.
- Dado que he fallado 3 intentos consecutivos de inicio de sesión, cuando intento autenticarme nuevamente dentro de los siguientes 15 minutos, entonces mi cuenta figura en estado «Bloqueado» temporalmente y veo el tiempo restante de espera.
- Dado que mi cuenta se encuentra en estado «Inactivo», cuando ingreso mis credenciales correctas, entonces el sistema impide el ingreso y veo el mensaje «Cuenta desactivada. Comuníquese con la administración».

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `iniciarSesión`. Las políticas de bloqueo por intentos fallidos y mensajes genéricos de error siguen las recomendaciones de OWASP Authentication Cheat Sheet.

---

### HU-02: Restablecer contraseña olvidada

**Como** usuario registrado (Administrador, Guardia o Residente)  
**Quiero** solicitar un enlace temporal a mi correo electrónico para restablecer mi contraseña  
**Para** recuperar el acceso a mi cuenta de forma autónoma cuando olvide mi clave.

**Contexto**  
Los residentes y trabajadores pueden olvidar su contraseña. El sistema genera un token de recuperación de un solo uso con vigencia de 30 minutos en hora de Quito.

**Criterios de aceptación**
- Dado que olvidé mi contraseña, cuando ingreso mi correo electrónico en la opción de recuperación y envío la solicitud, entonces veo una confirmación genérica en pantalla y recibo un enlace de un solo uso válido por 30 minutos si la cuenta está en estado «Activo».
- Dado que abro un enlace de recuperación vigente, cuando ingreso y confirmo una nueva contraseña de entre 8 y 16 caracteres (con al menos una mayúscula, una minúscula y un número), entonces el sistema actualiza mi clave, invalida el enlace utilizado y me permite iniciar sesión con la nueva contraseña.
- Dado que abro un enlace que superó los 30 minutos de vigencia o ya fue utilizado, cuando intento acceder al formulario de cambio, entonces el sistema rechaza la operación y me indica que debo solicitar un nuevo enlace.

**Prioridad**  
Alta

**Estimación**  
3 puntos de historia.

**Dependencias**  
HU-03 (Registrar cuenta de usuario) y servicio de notificaciones por correo.

**Notas**  
Caso de uso `reestablecerContraseña`. La expiración de tokens de un solo uso y la respuesta neutra ante correos no registrados se basan en las guías de NIST SP 800-63B.

---

### HU-03: Registrar cuenta de usuario

**Como** Administrador del condominio  
**Quiero** registrar nuevas cuentas ingresando los datos personales y el rol inicial del usuario  
**Para** habilitar el acceso al sistema a residentes, guardias y otros administradores.

**Contexto**  
Todo usuario del condominio debe ser dado de alta por el Administrador. Este registro crea la entidad base que luego se vincula con las obligaciones de pago (GRA), inmuebles (GRC), reservas (GRD), control de visitas (GRE) y comunicados (GRF).

**Criterios de aceptación**
- Dado que estoy autenticado como Administrador, cuando completo el formulario con cédula de 10 dígitos válida, nombres completos, correo electrónico único, teléfono de 10 dígitos y rol (Residente, Guardia o Administrador), entonces el sistema crea la cuenta en estado «Activo» y envía las credenciales iniciales al correo registrado.
- Dado que ya existe una cuenta con el mismo número de cédula o correo electrónico, cuando intento guardar el nuevo registro, entonces el sistema cancela la operación y veo el mensaje indicando qué dato ya se encuentra registrado.
- Dado que dejo vacío algún campo obligatorio o ingreso una cédula o correo con formato inválido, cuando confirmo el formulario, entonces el sistema impide el guardado y resalta los campos con error.

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
Ninguna.

**Notas**  
Caso de uso `registrarUsuario`. La validación de unicidad de cédula y correo asegura la trazabilidad entre módulos del sistema.

---

### HU-04: Actualizar datos personales de usuario

**Como** Administrador del condominio  
**Quiero** modificar los datos personales de un usuario y cambiar el estado de su cuenta entre «Activo» e «Inactivo»  
**Para** mantener actualizado el padrón del condominio y revocar el acceso cuando un residente o guardia se retire.

**Contexto**  
Desde la gestión de usuarios, el Administrador puede editar información de contacto (nombres, correo, teléfono) o desactivar cuentas mediante baja lógica para conservar intactos los registros históricos asociados en otros módulos.

**Criterios de aceptación**
- Dado que selecciono un usuario desde la gestión administrativa, cuando edito sus nombres, correo o teléfono (sin duplicar registros existentes) y confirmo, entonces el sistema guarda los cambios y registra la fecha de última modificación.
- Dado que selecciono una cuenta en estado «Activo», cuando cambio su estado a «Inactivo» y confirmo la acción, entonces la cuenta pasa a «Inactivo», se conserva todo su historial en el sistema y queda bloqueado cualquier nuevo inicio de sesión.

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `actualizarUsuario` con extensión `actualizarDatosPersonales` (`<<extend>>`). La baja lógica evita errores de integridad referencial con GRA, GRC, GRD, GRE y GRF.

---

### HU-05: Asignar y modificar rol y permisos de usuario

**Como** Administrador del condominio  
**Quiero** asignar o modificar el rol y los permisos de acceso de los usuarios registrados  
**Para** asegurar que cada integrante del condominio tenga únicamente los privilegios acordes a su función.

**Contexto**  
El Administrador gestiona el control de acceso basado en roles (RBAC), permitiendo cambiar el perfil de un usuario (Administrador, Guardia o Residente) o ajustar los permisos específicos sobre los módulos del sistema.

**Criterios de aceptación**
- Dado que estoy autenticado como Administrador, cuando selecciono un usuario activo y modifico su rol (Administrador, Guardia o Residente) o sus permisos específicos, entonces el sistema actualiza sus privilegios y los aplica en su siguiente sesión.
- Dado que existe únicamente un usuario con rol «Administrador» en estado «Activo», cuando intento cambiar su rol a otro perfil o desactivar su cuenta, entonces el sistema bloquea la operación y veo el mensaje «Debe existir al menos un Administrador activo en el sistema».

**Prioridad**  
Alta

**Estimación**  
5 puntos de historia.

**Dependencias**  
HU-03 (Registrar cuenta de usuario) y HU-04 (Actualizar datos personales de usuario).

**Notas**  
Caso de uso `actualizarUsuario` con extensiones `actualizarPermisos` y `actualizarRolDeUsuario` (`<<extend>>`). Implementa el estándar NIST RBAC (Role-Based Access Control).

---

### HU-06: Consultar y filtrar usuarios del condominio

**Como** Administrador o Guardia  
**Quiero** buscar y filtrar usuarios por nombre, cédula, rol o estado  
**Para** verificar la identidad y vigencia de residentes o trabajadores en tareas de administración o control de acceso en garita.

**Contexto**  
El Administrador consulta el listado completo para gestión del padrón, mientras que el Guardia requiere verificar residentes activos desde garita para autorizar visitas en el módulo GRE.

**Criterios de aceptación**
- Dado que estoy autenticado como Administrador, cuando busco por nombre o cédula o filtro por rol o estado en la consulta de usuarios, entonces veo la lista de coincidencias con cédula, nombres completos, correo, teléfono, rol y estado.
- Dado que estoy autenticado con rol «Guardia» y busco un residente para validar un ingreso, cuando se muestran los resultados, entonces veo únicamente nombre completo, estado («Activo» o «Inactivo») y datos básicos de contacto, sin acceso a permisos internos ni configuración administrativa.
- Dado que ingreso un criterio de búsqueda sin coincidencias, cuando ejecuto la consulta, entonces veo una tabla vacía con el mensaje «No se encontraron usuarios con los criterios ingresados».

**Prioridad**  
Media

**Estimación**  
3 puntos de historia.

**Dependencias**  
HU-03 (Registrar cuenta de usuario).

**Notas**  
Caso de uso `consultarUsuario`. Provee la consulta de validación de residentes requerida por el módulo GRE (Check-in) aplicando el principio de mínimo privilegio para el rol Guardia.