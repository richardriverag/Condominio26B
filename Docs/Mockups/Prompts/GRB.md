Tomando en cuenta mi HU;


Y las siguientes modificaciones con respecto a la misma:
El usuario debera crear su contraseña en el mismo momento de inicio de sesión, no habra el uso de padrones, ni mas de un condominio, sera unicamente un condominio con x unidades, y tomando en cuenta los demás requisitos que lees, podrias generar nuevos mockups para la aplicacion de tipo escritorio, con el siguiente formato:
En base al diagrama de casos de uso del módulo de Gestión de Usuarios enviado, ayúdame a diseñar 4 mockups interactivos en low-fidelity wireframes para una aplicación móvil



Mantén un diseño minimalista en escala de grises/tonos claros, eliminando por códigos técnicos o etiquetas de actores, incluye estos siguientes elementos en cada pantalla:

1. Inicio de sesión:
  - Placeholder minimalista para el logotipo y título limpio de bienvenida.
  - Campo de correo electrónico o usuario.
  - Campo de contraseña con botón integrado para mostrar/ocultar texto.
  - Enlace directo a "¿Olvidaste tu contraseña?" y botón principal de inicio de sesión.

2. Restablecimiento de contraseña (flujo en 2 pasos):
- Barra superior (AppBar) con botón de regreso e indicador visual del paso actual.
  - El usuario configura 1 o 2 preguntas secretas en el mismo momento en que crea su contraseña (primer ingreso). Al olvidar su clave, valida su correo, cédula y respuestas para pasar al Paso 2.

3. Registro / Creación de usuario:
- Barra superior con botón de regreso y título "Nuevo usuario".
  - Sección de datos personales: placeholder circular para foto de perfil y campos básicos (nombre completo, correo electrónico, teléfono/identificación).
  - Sección de rol y acceso: selector tipo pastillas (chips) para elegir el rol (Administrador, Guardia, Residente) .
  - Sección de permisos iniciales: lista con interruptores (switches) que se ajustan dinámicamente según el rol seleccionado, más barra inferior fija con botón "Crear usuario".

4. Modificación de usuario:
- Barra superior con título "Editar usuario" y tarjeta de contexto superior para seleccionar o visualizar el usuario activo.
  - Control segmentado (pestañas) para alternar entre las 3 vistas de edición:
    - Pestaña "Datos": formulario editable de información personal (nombre, correo, teléfono).
    - Pestaña "Rol": selector de cambio de rol mediante pastillas/radio buttons.
    - Pestaña "Permisos": listado de accesos y privilegios con switches individuales.
  - Barra inferior fija con botón "Guardar cambios".