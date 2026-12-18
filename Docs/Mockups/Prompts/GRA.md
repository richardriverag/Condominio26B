# Mejora del módulo Pagos y Finanzas en Figma

Ayúdanos a revisar el prototipo de escritorio de Condominio26B, considerando que la aplicación se desarrollará en Java utilizando Swing en el entorno de desarrollo NetBeans. Queremos que el residente pueda ver cuánto debe, pagar y consultar qué pasó con su pago. También queremos probar cómo el administrador revisa y resuelve esos pagos.

Parte del [prototipo en Figma](https://www.figma.com/design/Kf5nrODEdczftUxc4CFk9b/Sin-t%C3%ADtulo?node-id=21-9534), las [historias de usuario del Grupo A](https://github.com/richardriverag/Condominio26B/blob/main/Docs/HU/HistoriasUsuario_GRA.md), el [diagrama de casos de uso](https://github.com/richardriverag/Condominio26B/blob/main/Docs/Diagramas/CU/Diagrama_PagosFinanzas_GRA.png) y el [diagrama de clases](https://github.com/richardriverag/Condominio26B/blob/main/Docs/C%C3%B3digos/Clase/Clase_PagosFinanzas_GRA.puml).

Mantén la trazabilidad entre las historias de usuario, los casos de uso, el diagrama de clases y las interfaces del prototipo. Cada funcionalidad representada debe corresponder con los requerimientos definidos, respetando los actores, las responsabilidades de las clases y las reglas de negocio. 

# Cómo se debe que ver

Trabaja sobre una copia de Pagos y Finanzas · Escritorio. Mantén el formato de escritorio de 1366 × 768, el diseño de baja fidelidad en escala de grises y los textos en español. Usa datos ficticios en USD, también en el simulador bancario y en los comprobantes.

Considera las características de Java Swing al diseñar las interfaces. Utiliza una distribución que pueda implementarse posteriormente en NetBeans mediante ventanas, paneles, tablas, botones, campos de texto, listas desplegables y cuadros de diálogo.

En el estado de cuenta, lo primero que debería verse es cuánto falta pagar y cuándo vence. En cada tarjeta de deuda deja juntos el período, el monto, la referencia y el estado. Si alguien quiere más información, puede entrar a Ver desglose.

Nos gustaría que en cada paso se entienda qué botón usar y qué va a pasar al hacer clic. Sirven nombres concretos como Elegir método de pago o Consultar resultado. Si una tarjeta abre otra pantalla, haz que se pueda seleccionar completa. Cuando haya un dato incorrecto, pon el mensaje junto al campo y di cómo corregirlo.

Reutiliza las pantallas y conexiones que ya funcionan. Evita generar una cantidad excesiva de interfaces y utiliza cuadros de diálogo para confirmaciones, advertencias, errores y resultados cuando corresponda.

### Recorridos que hay que dejar listos

- **Residente:** estado de cuenta, detalle de cuota, pago y seguimiento. Deja conectados los métodos de tarjeta de crédito, tarjeta de débito, transferencia, efectivo y el plan de cuotas según las HU. Si un intento sigue abierto, explica por qué todavía no se puede iniciar otro. En el historial aparecen los pagos aplicados.

- **Administrador:** consulta de pagos pendientes, verificación de efectivo y transferencias, aprobación, rechazo y resolución de inconsistencias según las HU y los casos de uso correspondientes.

Mantén la coherencia entre los estados de pago mostrados en las interfaces y los definidos en el diagrama de clases. Respeta las condiciones de cada método de pago, las reglas del plan de cuotas y las responsabilidades de los usuarios.

# Antes de entregar

Deja los marcos editables, los botones conectados y un enlace de presentación para cada rol. Prueba un pago aplicado, un rechazo con reintento, una transferencia en revisión, una referencia vencida, el pago de la primera cuota y una resolución del administrador. Comprueba qué pasa al volver y qué opción queda disponible al final de cada recorrido.

Verifica que las interfaces sean viables de implementar mediante Java Swing en NetBeans y que exista trazabilidad entre los documentos del módulo y el prototipo.