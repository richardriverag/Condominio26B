En base al diagrama de casos de uso del módulo de Gestión de Usuarios enviado, ayúdame a diseñar 4 mockups interactivos en low-fidelity wireframes para una aplicación móvil

Mantén un diseño minimalista en escala de grises/tonos claros, eliminando por códigos técnicos o etiquetas de actores, incluye estos siguientes elementos en cada pantalla:

1. Inicio de sesión:
   - Placeholder minimalista para el logotipo y título limpio de bienvenida.
   - Campo de correo electrónico o usuario.
   - Campo de contraseña con botón integrado para mostrar/ocultar texto.
   - Enlace directo a "¿Olvidaste tu contraseña?" y botón principal de inicio de sesión.

2. Restablecimiento de contraseña (flujo en 2 pasos):
   - Barra superior (AppBar) con botón de regreso e indicador visual del paso actual (Paso 1 de 2 / Paso 2 de 2).
   - Paso 1: Campo para ingresar correo electrónico registrado y botón para enviar código de verificación.
   - Paso 2: Campo para código de verificación, campos para nueva contraseña y confirmación, checklist minimalista de seguridad mínima y botón para guardar cambios.

3. Registro / Creación de usuario:
   - Barra superior con botón de regreso y título "Nuevo usuario".
   - Sección de datos personales: placeholder circular para foto de perfil y campos básicos (nombre completo, correo electrónico, teléfono/identificación).
   - Sección de rol y acceso: selector tipo pastillas (chips) para elegir el rol (Administrador, Guardia, Residente) y campo de contraseña temporal con botón para generarla automáticamente.
   - Sección de permisos iniciales: lista con interruptores (switches) que se ajustan dinámicamente según el rol seleccionado, más barra inferior fija con botón "Crear usuario".

4. Modificación de usuario:
   - Barra superior con título "Editar usuario" y tarjeta de contexto superior para seleccionar o visualizar el usuario activo.
   - Control segmentado (pestañas) para alternar entre las 3 vistas de edición:
     * Pestaña "Datos": formulario editable de información personal (nombre, correo, teléfono).
     * Pestaña "Rol": selector de cambio de rol mediante pastillas/radio buttons.
     * Pestaña "Permisos": listado de accesos y privilegios con switches individuales.
   - Barra inferior fija con botón "Guardar cambios".