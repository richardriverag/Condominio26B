# Historias de usuario de Pagos y Finanzas

**Condominio26B · Grupo A · Diseño de Software**

Los actores, los casos de uso y sus relaciones se toman del diagrama actualizado del módulo. El prototipo móvil aporta los flujos de consulta y registro, la referencia de efectivo, el estado «En verificación» y un ejemplo de plan de dos cuotas. Las plataformas consultadas sirven como referencia de diseño. Para la entrega académica, la Entidad Bancaria opera mediante un simulador con datos ficticios. Las confirmaciones, acreditaciones y devoluciones bancarias se demuestran con eventos de prueba. La selección de un proveedor y la conexión a un banco real corresponden a una implementación posterior.

### Reglas compartidas propuestas

Cada pago se vincula a una sola obligación. Si existe un plan activo, se vincula a la primera cuota pendiente y se exige el importe íntegro de esa cuota. En el alcance inicial se admite un solo intento activo por obligación. El residente puede cancelar una referencia de efectivo antes de entregar el dinero. La referencia queda inhabilitada y el residente puede elegir otro método para la misma obligación. Una transferencia bloquea otros intentos para la misma obligación mientras espera el resultado bancario o la revisión administrativa. Si el banco acreditó la transferencia y el Administrador rechazó su asociación, el caso pasa a «Pendiente de resolución» y el bloqueo continúa hasta que se resuelva. Durante ese estado, el residente puede consultar el motivo y se conservan el saldo y el historial de pagos aplicados. Antes de aplicar cualquier pago, el sistema comprueba que el importe y la moneda corresponden al registro, que la obligación o la cuota todavía admite ese abono y que el pago todavía no se aplicó. La aplicación actualiza el saldo, el historial y el estado del pago en una sola operación. Los estados del trámite se consultan en el detalle del pago. El historial contiene únicamente movimientos aplicados.

GRA conserva la identidad del responsable original de cada obligación y la unidad oficial de GRC. Una mudanza no transfiere la deuda al nuevo ocupante. GRB proporciona las identidades, la residencia vigente y los permisos por condominio. Finanzas distingue al responsable de la deuda, a quien paga y al administrador que verifica. Esta distinción no autoriza por sí sola pagos de terceros.


## HU-A01: Consultar el estado de cuenta y el historial

**Como** residente\
**Quiero** consultar el saldo, el vencimiento de mi cuota y mis pagos anteriores\
**Para** saber cuánto debo y verificar qué pagos se aplicaron

### Contexto

El residente consulta las obligaciones a su cargo y los pagos que tiene permiso para ver. El detalle muestra el seguimiento de cada trámite. El historial contiene los pagos aplicados.

### Criterios de aceptación

- **Dado** que tengo una obligación con saldo pendiente, **cuando** abro el estado de cuenta, **entonces** veo el saldo, el período y el próximo vencimiento pendiente.
- **Dado** que tengo un pago en estado «En verificación», «En revisión administrativa», «Pendiente de resolución», «Pendiente de pago en administración» o «Rechazado», **cuando** consulto el seguimiento y el historial, **entonces** veo el estado y el motivo disponible en el detalle del pago, con el mismo saldo anterior y sin un movimiento aplicado en el historial.
- **Dado** que cambió el residente de una unidad con deuda, **cuando** el nuevo residente consulta su cuenta, **entonces** la deuda anterior sigue vinculada al responsable original y el nuevo residente no ve sus datos ni su historial.
- **Dado** que una referencia o un pago que puedo consultar quedó «Cancelada», «Vencida», «Devuelta» o «Reasignada», **cuando** consulto el detalle original, **entonces** veo el resultado y el saldo vigente de esa obligación. Si hubo una reasignación, el movimiento aplicado aparece en el historial de la obligación de destino.
- **Dado** que tengo un plan activo de dos cuotas para una obligación con saldo inicial de USD 65,00 y ya se aplicó el pago de la primera cuota de USD 32,50 según HU-A05, **cuando** consulto el estado de cuenta, **entonces** veo USD 32,50 pendientes, la segunda cuota como próxima y un movimiento de USD 32,50 con la fecha de aplicación, el método y la obligación asociada.
- **Dado** que el saldo restante de una obligación se paga por completo, **cuando** consulto el estado de cuenta, **entonces** veo saldo cero para esa obligación y el último pago en el historial.

### Prioridad

Alta

### Estimación

3 puntos de historia.

### Dependencias

Identidad y permisos de GRB, unidad oficial de GRC y registros de obligaciones y pagos de GRA.

### Notas

GRA-CU02 · Consultar estado de cuenta. La separación entre el resumen de la obligación y el historial se apoya en la guía para residentes de ComunidadFeliz [1]. Se propone mostrar el seguimiento de pendientes y rechazos en el detalle del pago.

---

## HU-A02: Pagar con tarjeta de crédito o débito

**Como** residente\
**Quiero** pagar mi cuota con una tarjeta de crédito o débito\
**Para** cubrir mi obligación de forma electrónica

### Contexto

Crédito y débito incluyen «Procesar Pago Electrónico». En la opción «Tarjeta», el residente elige crédito o débito y completa el formulario con datos de prueba. El simulador envía al sistema un evento identificado con la referencia de la solicitud, el identificador de la operación, el estado, el importe y la moneda. Los eventos «Aprobado» y «Rechazado» son definitivos para el resultado de la autorización. «Pendiente» conserva la operación en verificación. Si el banco confirma un cobro con datos distintos de los esperados, el simulador permite confirmar después su devolución íntegra.

### Criterios de aceptación

- **Dado** que tengo una obligación con saldo pendiente disponible para pagar, **cuando** elijo tarjeta de crédito o débito, **entonces** veo el importe y la obligación antes de continuar a la autorización.
- **Dado** que la Entidad Bancaria todavía no comunica un resultado definitivo, **cuando** consulto la operación, **entonces** veo «En verificación», puedo volver a consultar el resultado y el sistema impide iniciar otro pago para la misma obligación mientras el intento siga pendiente.
- **Dado** que el banco confirma definitivamente el éxito de una operación identificada por primera vez y el importe y la moneda coinciden con lo esperado, **cuando** el sistema procesa la confirmación, **entonces** el pago pasa a «Aplicado», el saldo disminuye por ese importe y aparece un movimiento en el historial. Si la confirmación se repite, incluso de forma simultánea, se conserva un único movimiento y un solo descuento.
- **Dado** que una tarjeta fue rechazada por el banco, **cuando** consulto el resultado, **entonces** veo «Rechazado», puedo iniciar otro intento con tarjeta o cambiar de método y el saldo se mantiene.
- **Dado** que el simulador confirma un cobro con un importe o una moneda distintos de los esperados, **cuando** el sistema procesa el evento, **entonces** el pago queda «Pendiente de resolución», veo el motivo en el detalle y se bloquea otro intento para esa obligación. El saldo y el historial se conservan.
- **Dado** que hay un cobro de tarjeta «Pendiente de resolución» por discrepancia de importe o moneda, **cuando** el simulador confirma la devolución íntegra de esa operación, **entonces** la operación queda «Devuelta» en el seguimiento, el saldo y el historial de pagos aplicados se conservan y puedo iniciar otro intento para la misma obligación.

### Prioridad

Alta

### Estimación

8 puntos de historia.

### Dependencias

Cuota pendiente, Entidad Bancaria y aplicación del pago identificado.

### Notas

GRA-CU01 · Registrar pago. La confirmación llega por un evento del simulador al sistema. El sistema procesa una sola vez cada confirmación de la misma operación. La pantalla de retorno permite consultar el resultado de la operación. Un pago aplicado muestra su importe y el movimiento correspondiente, sin opción de reintento.

---

## HU-A03: Pagar mediante transferencia bancaria

**Como** residente\
**Quiero** consultar los datos de transferencia y pagar mi cuota con mi banco\
**Para** asociar el pago con la cuota de mi departamento

### Contexto

La transferencia incluye «Procesar Pago Electrónico». En el alcance académico, la Entidad Bancaria simulada envía al sistema la acreditación con identificador único del movimiento, fecha, importe, moneda y referencia informada, si está disponible. También puede informar el cierre definitivo de una solicitud sin abono y confirmar una devolución por identificador de movimiento.

### Criterios de aceptación

- **Dado** que selecciono transferencia para una obligación con saldo disponible, **cuando** solicito los datos de pago, **entonces** veo el beneficiario, los datos de destino, el importe, la moneda y una referencia única de la solicitud.
- **Dado** que tengo una referencia de transferencia y el banco todavía no acredita el abono, **cuando** consulto el trámite, **entonces** veo «En verificación» por confirmación bancaria pendiente y puedo volver a consultar mi referencia.
- **Dado** que la transferencia sigue «En verificación» y el simulador confirma que la solicitud se cerró sin abono acreditado, **cuando** consulto el trámite, **entonces** veo «Rechazado» con el motivo, conservo mi saldo y puedo iniciar otro pago para la misma obligación.
- **Dado** que la Entidad Bancaria informa un abono acreditado asociado a la solicitud, **cuando** consulto el trámite antes de la aprobación, **entonces** veo «En revisión administrativa» y el saldo todavía conserva su importe anterior.
- **Dado** que el Administrador aprueba un abono que coincide en referencia, importe y moneda, **cuando** consulto el resultado, **entonces** veo «Aplicado», el saldo disminuye por el importe aprobado y aparece un movimiento en el historial.
- **Dado** que el banco acreditó la transferencia y el Administrador rechazó su asociación con la obligación, **cuando** consulto el resultado, **entonces** veo «Pendiente de resolución» y el motivo. El saldo se conserva y el historial no muestra el abono como aplicado. Se bloquean nuevos intentos para esa obligación hasta su resolución.

### Prioridad

Alta

### Estimación

5 puntos de historia.

### Dependencias

Referencia de la solicitud, datos bancarios de acreditación y GRA-CU03.

### Notas

GRA-CU01 · Registrar pago. El residente puede presentar al Administrador el comprobante de prueba que identifica el movimiento y su unidad. HU-A06 cubre la conciliación y el cierre de solicitudes asociadas a una transferencia acreditada. El administrador contrasta la acreditación con la solicitud en GRA-CU03. El detalle muestra «Aplicado» si se validó para la misma obligación, «Reasignada» si se aplicó a otra obligación de la misma unidad o «Devuelta» si se confirmó la devolución. La obligación original queda habilitada para otro pago si conserva saldo, el intento ya se cerró y ya no existe otro bloqueo.

---

## HU-A04: Pagar en efectivo en administración

**Como** residente\
**Quiero** generar una referencia para pagar mi cuota en efectivo\
**Para** presentarla en administración y vincular mi pago a la cuota correcta

### Contexto

El residente presenta la referencia en administración. El Administrador localiza el pago y su obligación, cuenta el dinero y confirma su recepción dentro de GRA-CU03. La referencia caduca 7 días después de su generación a la misma hora de Quito. El detalle muestra la fecha y hora de vencimiento. La confirmación genera un comprobante digital interno visible para el residente.

### Criterios de aceptación

- **Dado** que tengo una obligación con saldo disponible, **cuando** selecciono efectivo, **entonces** veo una referencia única, el importe exacto, el vencimiento de la referencia y la indicación de pagar presencialmente en administración. Mientras no se entregue el dinero y la referencia siga activa, figura «Pendiente de pago en administración» y el saldo se mantiene.
- **Dado** que tengo una referencia de efectivo activa y todavía no he entregado el dinero, **cuando** cancelo la referencia desde el detalle del pago, **entonces** la referencia figura como «Cancelada» y queda inhabilitada para el cobro. El saldo se mantiene y puedo elegir otro método para la misma obligación.
- **Dado** que una referencia de efectivo sigue pendiente de cobro al llegar su fecha y hora de vencimiento, **cuando** consulto el detalle, inicio otro pago o se intenta confirmar el cobro, **entonces** la referencia figura «Vencida», queda inhabilitada y se libera el bloqueo de la obligación. El saldo se conserva y puedo generar otra referencia o cambiar de método.
- **Dado** que presento una referencia válida y entrego el importe exacto, **cuando** el Administrador confirma la recepción, **entonces** veo «Aplicado», el saldo disminuye por el importe recibido y aparece un movimiento en el historial. Puedo abrir el comprobante digital en el detalle del pago.
- **Dado** que presento una referencia inexistente, cancelada o vencida, o entrego un importe distinto del esperado, **cuando** el Administrador comprueba los datos antes de recibir el dinero, **entonces** se indica qué dato debe corregirse, el Administrador no acepta el efectivo y el saldo permanece igual. Una referencia inexistente no genera un registro de pago.

### Prioridad

Media

### Estimación

5 puntos de historia.

### Dependencias

Generación de referencias, atención en administración y GRA-CU03.

### Notas

GRA-CU01 · Registrar pago. El efectivo se verifica en administración sin intervención bancaria. Se registra por separado a quien paga y al administrador que recibe el dinero. El comprobante incluye identificador, referencia, unidad, obligación o cuota, fecha de recepción, importe, moneda y método.

Si el residente presenta el importe equivocado con una referencia válida, puede completar o corregir el importe antes de que se confirme la recepción. Si la atención termina sin corregirlo, el Administrador puede rechazar el intento identificado según HU-A06.

---

## HU-A05: Registrar un plan de pago en cuotas

**Como** residente\
**Quiero** revisar y registrar un plan con sus importes y vencimientos\
**Para** organizar el pago de mi saldo en varias fechas

### Contexto

Se propone un plan para el residente autenticado responsable de una obligación con saldo positivo, suficiente para dividirse en dos importes de al menos un centavo, sin plan activo, intento de pago pendiente ni transferencia pendiente de resolución para esa obligación. El plan divide el saldo de esa obligación en dos cuotas sin recargos. El residente paga cada cuota con un método de HU-A02, HU-A03 o HU-A04. Una cuota pendiente pasa a «Vencida» al día calendario siguiente de su vencimiento, en hora de Quito. El plan permanece activo, con el mismo calendario y sin recargos por mora. La primera cuota pendiente, vencida o vigente, conserva el orden de pago. El calendario se mantiene hasta completar ambas cuotas.

### Criterios de aceptación

- **Dado** que tengo una obligación que cumple los requisitos del plan, **cuando** previsualizo el calendario, **entonces** veo dos cuotas cuya suma es el saldo. La primera vence a los 10 días calendario del registro previsto y la segunda a los 40. Si sobra un centavo al dividir, se suma a la segunda.
- **Dado** que ya tengo un plan activo, un intento de pago pendiente o una transferencia pendiente de resolución para esa obligación, **cuando** intento registrar otro plan, **entonces** el sistema impide el registro e indica la condición que lo bloquea.
- **Dado** que confirmo el calendario de una obligación elegible, **cuando** el sistema registra el plan, **entonces** veo los dos importes, sus vencimientos calculados a partir de la fecha de registro y el próximo vencimiento. El saldo total sigue igual y no se genera un movimiento de pago.
- **Dado** que tengo dos cuotas pendientes, **cuando** inicio un pago del plan, **entonces** el sistema asocia la solicitud a la primera cuota pendiente por orden de vencimiento y solicita su importe íntegro. Puedo elegir crédito, débito, transferencia o efectivo para cada cuota.
- **Dado** que la primera cuota pendiente superó su fecha de vencimiento, **cuando** consulto el plan e inicio su pago, **entonces** la cuota aparece «Vencida» y todavía puedo pagar su importe original. El saldo total, el vencimiento de la segunda cuota y el orden de pago se conservan hasta que se aplique un pago.
- **Dado** que se aplica el pago íntegro de la segunda cuota, **cuando** consulto el plan, **entonces** ambas figuran pagadas, el saldo de la obligación queda en cero y el plan figura completado.

### Prioridad

Media

### Estimación

5 puntos de historia.

### Dependencias

Saldo de la obligación, cálculo del calendario y aplicación de pagos de HU-A02 a HU-A04.

### Notas

GRA-CU05 · Registrar plan de cuotas. El pago posterior de cada cuota corresponde a GRA-CU01 · Registrar pago. El calendario se puede consultar mientras el plan esté activo. El prototipo ilustra dos vencimientos. Los plazos de 10 y 40 días, la elegibilidad, el redondeo y el orden de asignación son propuestas del Grupo A.

La reprogramación y la cancelación de un plan activo quedan fuera del alcance inicial. La cancelación de una referencia de efectivo sigue disponible según HU-A04 y permite cambiar de método para pagar la cuota.

---

## HU-A06: Verificar pago

**Como** administrador\
**Quiero** revisar un pago registrado que esté pendiente de verificación y decidir si lo apruebo\
**Para** que el estado de cuenta refleje los pagos aprobados

### Contexto

El Administrador autenticado verifica transferencias acreditadas y cobros presenciales en efectivo dentro del condominio asignado. Consulta unidad, obligación o cuota del plan, método, referencia e importe esperado. Para una transferencia contrasta además el identificador, la fecha, la moneda, la referencia y el importe del abono acreditado. Para efectivo coteja la referencia presentada y cuenta el importe entregado. La bandeja de abonos sin conciliar muestra los datos bancarios, el motivo y la solicitud asociada cuando se conoce.

### Criterios de aceptación

- **Dado** que hay una transferencia acreditada pendiente de revisión o una referencia de efectivo presentada en administración, **cuando** abro el registro, **entonces** veo al responsable, al pagador identificado, la unidad, la obligación o cuota, el importe esperado y la evidencia correspondiente al método para decidir si apruebo.
- **Dado** que hay una transferencia con referencia, moneda e importe coincidentes o un cobro presencial con referencia válida e importe exacto recibido, **cuando** apruebo el registro, **entonces** la aprobación y la actualización del estado de cuenta se completan juntas. El pago figura «Aplicado», el saldo baja una vez y el historial contiene un solo movimiento. Repetir la aprobación no genera otro descuento.

### Prioridad

Alta.

### Estimación

13 puntos de historia.

### Dependencias

Pago registrado o movimiento acreditado sin conciliar, permisos de Administrador del condominio, simulador bancario, datos del abono o recepción en efectivo y actualización del estado de cuenta.

### Notas

GRA-CU03 · Verificar pago. «Verificar pago» incluye «Registrar resultado». «Actualizar saldo» extiende «Registrar resultado» cuando el pago queda aprobado. «Notificar resultado» lo extiende cuando cambia el estado. Para tarjeta, el mismo control de unicidad se aplica al procesar la confirmación definitiva de HU-A02. La identidad del pago se controla mediante el identificador del proveedor con tarjeta, el identificador del abono en transferencia y la referencia única en efectivo. 

La devolución se tramita por el importe íntegro y al origen del abono en el simulador. Una reasignación exige una solicitud de destino vigente sin otro intento incompatible y una obligación de la misma unidad verificada. Las devoluciones parciales y las reasignaciones entre unidades quedan fuera del alcance inicial. La estimación propuesta de 13 puntos cubre permisos, conciliación, resolución, auditoría y controles para evitar aplicaciones duplicadas.
---

## HU-A07: Recibir recordatorios de pago

**Como** residente responsable de una obligación\
**Quiero** recibir un aviso antes de que venza mi próximo pago\
**Para** conocer el importe pendiente y pagar a tiempo

### Contexto

GRA-CU04 · Enviar recordatorio de pago. Finanzas revisa automáticamente los vencimientos y solicita a Comunicación (GRF) la distribución del aviso. El residente no necesita abrir la aplicación ni iniciar un pago.

### Criterios de aceptación

- **Dado** que tengo una obligación pendiente sin plan, **cuando** llega la fecha programada y Finanzas confirma que aún debo ese importe, **entonces** solicita a GRF un aviso dirigido a mí con la obligación, el importe pendiente y el vencimiento.
- **Dado** que tengo un plan activo, **cuando** corresponde enviar el recordatorio, **entonces** el aviso indica el importe y el vencimiento de la primera cuota pendiente.
- **Dado** que ya se pagó la obligación o la cuota prevista, **cuando** Finanzas vuelve a comprobar el saldo antes de solicitar el aviso, **entonces** descarta el recordatorio de ese vencimiento.
- **Dado** que GRF ya aceptó el aviso para el mismo destinatario, obligación o cuota y vencimiento programado, **cuando** se repite la revisión, **entonces** Finanzas no solicita nuevamente ese aviso.

### Prioridad

Pendiente de acordar con el Grupo A.

### Estimación

Pendiente de estimación por el Grupo A.

### Dependencias

Identidad del responsable en GRB, saldo y calendario de GRA, y distribución de avisos mediante GRF. La integración propuesta se vincula con GRF-CU08 · Notificar a los destinatarios.

### Notas

La anticipación, la frecuencia y la gestión de fallos de entrega quedan por acordar con GRF. La aceptación de la solicitud por GRF no demuestra que el residente haya leído el mensaje. Un fallo de envío conserva el saldo y el historial.

