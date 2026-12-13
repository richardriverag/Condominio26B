# Mejora del módulo Pagos y Finanzas en Figma

Ayúdanos a revisar el prototipo móvil de Condominio26B. Queremos que el residente pueda ver cuánto debe, pagar y consultar qué pasó con su pago. También queremos probar cómo el administrador revisa y resuelve esos pagos.

Parte del [prototipo en Figma](https://www.figma.com/design/Kf5nrODEdczftUxc4CFk9b/Sin-t%C3%ADtulo?node-id=5-2&t=L3ttlS2rEEmfEFYz-1), las [historias de usuario del Grupo A](https://github.com/richardriverag/Condominio26B/blob/main/Docs/HU/HistoriasUsuario_GRA.md) y el [diagrama de casos de uso](https://github.com/richardriverag/Condominio26B/blob/main/Docs/Diagramas/CU/Diagrama_PagosFinanzas_GRA.png). Si algo no coincide, déjalo anotado para revisarlo con el grupo.

# Cómo queremos que se vea
Trabaja sobre una copia de Pagos y Finanzas · Mejora UX. Mantén el formato móvil de 390 × 844, el diseño de baja fidelidad en escala de grises y los textos en español. Usa datos ficticios en USD, también en el simulador bancario y en los comprobantes.

En el estado de cuenta, lo primero que debería verse es cuánto falta pagar y cuándo vence. En cada tarjeta de deuda deja juntos el período, el monto, la referencia y el estado. Si alguien quiere más información, puede entrar a Ver desglose.

Nos gustaría que en cada paso se entienda qué botón usar y qué va a pasar al tocarlo. Sirven nombres concretos como Elegir método de pago o Consultar resultado. Si una tarjeta abre otra pantalla, haz que se pueda tocar completa. Cuando haya un dato incorrecto, pon el mensaje junto al campo y di cómo corregirlo.

Reutiliza las pantallas y conexiones que ya funcionan. Usa Auto Layout, componentes y variantes para que botones, campos, tarjetas y estados se vean consistentes. Puedes usar una escala de espaciado de 4, 8, 12, 16 y 24 px.

### Recorridos que hay que dejar listos

- **Residente:** estado de cuenta, detalle de cuota, pago y seguimiento. Deja conectados los métodos de tarjeta, transferencia, efectivo y el plan en cuotas según las HU. Si un intento sigue abierto, explica por qué todavía no se puede iniciar otro. En el historial aparecen los pagos aplicados.

Deja las pantallas editables y un enlace de presentación por rol. Prueba un pago aplicado, un rechazo con opción de reintento, una transferencia en revisión, una referencia vencida, el pago de la primera cuota y una resolución administrativa. Anota qué pudiste probar y qué falta implementar.

# Antes de entregar

Deja los marcos editables, los botones conectados y un enlace de presentación para cada rol. Prueba un pago aplicado, un rechazo con reintento, una transferencia en revisión, una referencia vencida, el pago de la primera cuota y una resolución del administrador. Comprueba qué pasa al volver y qué opción queda disponible al final de cada recorrido.

Cierra con una tabla corta con la historia de usuario, las pantallas o el enlace, lo que pudiste probar y lo que quedó pendiente. Aclara qué se simula en Figma y qué queda para implementación, en especial los permisos por rol, evitar pagos duplicados y actualizar el saldo y el historial juntos.