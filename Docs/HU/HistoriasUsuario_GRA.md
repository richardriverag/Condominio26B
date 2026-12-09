# Historias de usuario de Pagos y Finanzas

**Condominio26B · Grupo A · Diseño de Software**

Los actores, los casos de uso y sus relaciones se toman del diagrama actualizado del módulo. El prototipo móvil aporta los flujos de consulta y registro, la referencia de efectivo, el estado «En verificación» y un ejemplo de plan de dos cuotas. Las reglas operativas propuestas a continuación, las prioridades y los puntos de historia están pendientes de validación del Grupo A. Las plataformas consultadas sirven como referencia de diseño. Para la entrega académica, la Entidad Bancaria opera mediante un simulador con datos ficticios. Las confirmaciones, acreditaciones y devoluciones bancarias se demuestran con eventos de prueba. La selección de un proveedor y la conexión a un banco real corresponden a una implementación posterior.

### Reglas compartidas propuestas

Cada pago se vincula a una sola obligación. Si existe un plan activo, se vincula a la primera cuota pendiente y se exige el importe íntegro de esa cuota. En el alcance inicial se admite un solo intento activo por obligación. El residente puede cancelar una referencia de efectivo antes de entregar el dinero. La referencia queda inhabilitada y el residente puede elegir otro método para la misma obligación. Una transferencia bloquea otros intentos para la misma obligación mientras espera el resultado bancario o la revisión administrativa. Si el banco acreditó la transferencia y el Administrador rechazó su asociación, el caso pasa a «Pendiente de resolución» y el bloqueo continúa hasta que se resuelva. Durante ese estado, el residente puede consultar el motivo y se conservan el saldo y el historial de pagos aplicados. Antes de aplicar cualquier pago, el sistema comprueba que el importe y la moneda corresponden al registro, que la obligación o la cuota todavía admite ese abono y que el pago todavía no se aplicó. La aplicación actualiza el saldo, el historial y el estado del pago en una sola operación. El residente consulta únicamente las obligaciones y los pagos de su unidad. Los estados del trámite se consultan en el detalle del pago. El historial contiene únicamente movimientos aplicados.

## HU-01: Consultar el estado de cuenta y el historial

**Como** residente\
**Quiero** consultar el saldo, el vencimiento de mi cuota y mis pagos anteriores\
**Para** saber cuánto debo y verificar qué pagos se aplicaron

### Contexto

El residente consulta la información de su unidad. El estado de cuenta muestra sus obligaciones y el seguimiento de pagos. El historial de pagos aplicados muestra los movimientos que ya redujeron el saldo.

### Criterios de aceptación

- **Dado** que tengo una obligación con saldo pendiente, **cuando** abro el estado de cuenta, **entonces** veo el saldo, el período y el próximo vencimiento pendiente.
- **Dado** que tengo un pago en «En verificación», «En revisión administrativa», «Pendiente de resolución» o «Pendiente de pago en administración», **cuando** consulto el seguimiento y el historial, **entonces** veo el estado en el detalle del pago, con el mismo saldo anterior y sin un movimiento aplicado en el historial.
- **Dado** que tengo un intento rechazado, **cuando** consulto su detalle, **entonces** veo «Rechazado» y el motivo disponible para el residente, con el mismo saldo anterior y sin un movimiento aplicado.
- **Dado** que una referencia o un pago de mi unidad quedó «Cancelada», «Vencida», «Devuelta» o «Reasignada», **cuando** consulto el detalle original, **entonces** veo el resultado y el saldo vigente de esa obligación. Si hubo una reasignación, el movimiento aplicado aparece en el historial de la obligación de destino.
- **Dado** que tengo un plan activo de dos cuotas para una obligación con saldo inicial de USD 65,00 y ya se aplicó el pago de la primera cuota de USD 32,50 según HU-05, **cuando** consulto el estado de cuenta, **entonces** veo USD 32,50 pendientes, la segunda cuota como próxima y un movimiento de USD 32,50 con la fecha de aplicación, el método y la obligación asociada.
- **Dado** que el saldo restante de una obligación se paga por completo, **cuando** consulto el estado de cuenta, **entonces** veo saldo cero para esa obligación y el último pago en el historial.

### Prioridad

Alta

### Estimación

3 puntos de historia.

### Dependencias

Datos de cuotas, pagos y estados asociados a la unidad.

### Notas

CU-02 · Consultar Estado de Cuenta e Historial de Pagos. La separación entre el resumen de la obligación y el historial se apoya en la guía para residentes de ComunidadFeliz [1]. Se propone mostrar el seguimiento de pendientes y rechazos en el detalle del pago.

---

## HU-02: Pagar con tarjeta de crédito o débito

**Como** residente\
**Quiero** pagar mi cuota con una tarjeta de crédito o débito\
**Para** cubrir mi obligación de forma electrónica

### Contexto

Crédito y débito incluyen «Procesar Pago Electrónico». El residente usa la opción «Tarjeta» del prototipo y elige un medio de prueba en el simulador. El simulador envía al sistema un evento identificado con la referencia de la solicitud, el identificador de la operación, el estado, el importe y la moneda. Los eventos «Aprobado» y «Rechazado» son definitivos para el resultado de la autorización. «Pendiente» conserva la operación en verificación. Si el banco confirma un cobro con datos distintos de los esperados, el simulador permite confirmar después su devolución íntegra.

### Criterios de aceptación

- **Dado** que tengo una obligación con saldo pendiente disponible para pagar, **cuando** elijo tarjeta de crédito o débito, **entonces** veo el importe y la obligación antes de continuar a la autorización.
- **Dado** que la Entidad Bancaria todavía no comunica un resultado definitivo, **cuando** consulto la operación, **entonces** veo «En verificación», puedo volver a consultar el resultado y el sistema impide iniciar otro pago para la misma obligación mientras el intento siga pendiente.
- **Dado** que el banco confirma definitivamente el éxito de una operación identificada por primera vez y el importe y la moneda coinciden con lo esperado, **cuando** el sistema procesa la confirmación, **entonces** el pago pasa a «Aplicado», el saldo disminuye por ese importe y aparece un movimiento en el historial.
- **Dado** que una tarjeta fue rechazada por el banco, **cuando** consulto el resultado, **entonces** veo «Rechazado», puedo iniciar otro intento con tarjeta o cambiar de método y el saldo se mantiene.
- **Dado** que el simulador confirma un cobro con un importe o una moneda distintos de los esperados, **cuando** el sistema procesa el evento, **entonces** el pago queda «Pendiente de resolución», veo el motivo en el detalle y se bloquea otro intento para esa obligación. El saldo y el historial se conservan.
- **Dado** que hay un cobro de tarjeta «Pendiente de resolución» por discrepancia de importe o moneda, **cuando** el simulador confirma la devolución íntegra de esa operación, **entonces** la operación queda «Devuelta» en el seguimiento, el saldo y el historial de pagos aplicados se conservan y puedo iniciar otro intento para la misma obligación.
- **Dado** que un pago con tarjeta ya está aplicado, **cuando** vuelvo a consultarlo, **entonces** veo el importe aplicado y su movimiento en el historial, y la operación aplicada no ofrece la opción de reintentar.

### Prioridad

Alta

### Estimación

8 puntos de historia.

### Dependencias

Cuota pendiente, Entidad Bancaria y aplicación del pago identificado.

### Notas

CU-01 · Registrar Pago. Stripe [3] documenta estados de procesamiento, éxito y fallo reintentable. La aplicación automática tras la confirmación definitiva es una propuesta del Grupo A.

La confirmación llega por un evento del simulador al sistema. El sistema procesa una sola vez cada confirmación de la misma operación. La pantalla de retorno permite consultar el resultado de la operación.

---

## HU-03: Pagar mediante transferencia bancaria

**Como** residente\
**Quiero** consultar los datos de transferencia y pagar mi cuota con mi banco\
**Para** asociar el pago con la cuota de mi departamento

### Contexto

La transferencia incluye «Procesar Pago Electrónico». En el alcance académico, la Entidad Bancaria simulada envía al sistema la acreditación con identificador único del movimiento, fecha, importe, moneda y referencia informada, si está disponible. También puede informar el cierre definitivo de una solicitud sin abono y confirmar una devolución por identificador de movimiento. El Administrador coteja las acreditaciones con los pagos registrados en CU-03.

### Criterios de aceptación

- **Dado** que selecciono transferencia para una obligación con saldo disponible, **cuando** solicito los datos de pago, **entonces** veo el beneficiario, los datos de destino, el importe, la moneda y una referencia única de la solicitud.
- **Dado** que tengo una referencia de transferencia y el banco todavía no acredita el abono, **cuando** consulto el trámite, **entonces** veo «En verificación» por confirmación bancaria pendiente y puedo volver a consultar mi referencia.
- **Dado** que la transferencia sigue «En verificación» y el simulador confirma que la solicitud se cerró sin abono acreditado, **cuando** consulto el trámite, **entonces** veo «Rechazado» con el motivo, conservo mi saldo y puedo iniciar otro pago para la misma obligación.
- **Dado** que la Entidad Bancaria informa un abono acreditado asociado a la solicitud, **cuando** consulto el trámite antes de la aprobación, **entonces** veo «En revisión administrativa» y el saldo todavía conserva su importe anterior.
- **Dado** que el Administrador aprueba un abono que coincide en referencia, importe y moneda, **cuando** consulto el resultado, **entonces** veo «Aplicado», el saldo disminuye por el importe aprobado y aparece un movimiento en el historial.
- **Dado** que el banco acreditó la transferencia y el Administrador rechazó su asociación con la obligación, **cuando** consulto el resultado, **entonces** veo «Pendiente de resolución» y el motivo. El saldo se conserva y el historial no muestra el abono como aplicado.
- **Dado** que una transferencia acreditada para la obligación está «Pendiente de resolución», **cuando** intento iniciar otro pago para esa obligación, **entonces** la app bloquea el intento e indica que la transferencia sigue pendiente de resolución.
- **Dado** que el Administrador resuelve la transferencia pendiente según HU-06, **cuando** consulto el trámite, **entonces** veo «Aplicado» si se validó para la misma obligación, «Reasignada» si se aplicó a otra obligación de mi unidad o «Devuelta» si se confirmó la devolución. La obligación original queda habilitada para otro pago si conserva saldo, el intento ya se cerró y ya no existe otro bloqueo.

### Prioridad

Alta

### Estimación

5 puntos de historia.

### Dependencias

Referencia de la solicitud, datos bancarios de acreditación y CU-03.

### Notas

CU-01 · Registrar Pago. Stripe [4] sirve como referencia para identificar abonos y conciliar importes. La revisión previa a la aplicación es una regla académica propuesta. Si falta una referencia válida o el abono llega para una solicitud cerrada, el movimiento entra en la bandeja de abonos sin conciliar de HU-06. El residente puede presentar al Administrador el comprobante de prueba que identifica el movimiento y su unidad. HU-06 cubre la conciliación y el cierre de solicitudes asociadas a una transferencia acreditada.

---

## HU-04: Pagar en efectivo en administración

**Como** residente\
**Quiero** generar una referencia para pagar mi cuota en efectivo\
**Para** presentarla en administración y vincular mi pago a la cuota correcta

### Contexto

El residente presenta la referencia en administración. El Administrador localiza el pago y su obligación, cuenta el dinero y confirma su recepción dentro de CU-03. La referencia caduca 7 días después de su generación a la misma hora de Quito. El detalle muestra la fecha y hora de vencimiento. La confirmación genera un comprobante digital interno visible para el residente.

### Criterios de aceptación

- **Dado** que tengo una obligación con saldo disponible, **cuando** selecciono efectivo, **entonces** veo una referencia única, el importe exacto, el vencimiento de la referencia y la indicación de pagar presencialmente en administración.
- **Dado** que la referencia está activa y todavía no he entregado el dinero, **cuando** consulto el detalle, **entonces** veo «Pendiente de pago en administración» y el saldo sigue igual.
- **Dado** que tengo una referencia de efectivo activa y todavía no he entregado el dinero, **cuando** cancelo la referencia desde el detalle del pago, **entonces** la referencia figura como «Cancelada» y queda inhabilitada para el cobro. El saldo se mantiene y puedo elegir otro método para la misma obligación.
- **Dado** que una referencia de efectivo sigue pendiente de cobro al llegar su fecha y hora de vencimiento, **cuando** consulto el detalle, inicio otro pago o se intenta confirmar el cobro, **entonces** la referencia figura «Vencida», queda inhabilitada y se libera el bloqueo de la obligación. El saldo se conserva y puedo generar otra referencia o cambiar de método.
- **Dado** que presento una referencia válida y entrego el importe exacto, **cuando** el Administrador confirma la recepción, **entonces** veo «Aplicado», el saldo disminuye por el importe recibido y aparece un movimiento en el historial.
- **Dado** que el cobro en efectivo quedó «Aplicado», **cuando** abro su comprobante digital en el detalle del pago, **entonces** veo el identificador del comprobante, la referencia, la unidad, la obligación o cuota, la fecha de recepción, el importe, la moneda y el método.
- **Dado** que presento una referencia inexistente, cancelada o vencida, o entrego un importe distinto del esperado, **cuando** el Administrador comprueba los datos antes de recibir el dinero, **entonces** se indica qué dato debe corregirse, el Administrador no acepta el efectivo y el saldo permanece igual. Una referencia inexistente no genera un registro de pago.

### Prioridad

Media

### Estimación

5 puntos de historia.

### Dependencias

Generación de referencias, atención en administración y CU-03.

### Notas

CU-01 · Registrar Pago. AppFolio [2] documenta pagos en efectivo identificados mediante una ficha con código de barras en puntos participantes. El Grupo A propone adaptar la identificación al pago presencial en administración con una referencia por solicitud.

Si el residente presenta el importe equivocado con una referencia válida, puede completar o corregir el importe antes de que se confirme la recepción. Si la atención termina sin corregirlo, el Administrador puede rechazar el intento identificado según HU-06.

---

## HU-05: Registrar un plan de pago en cuotas

**Como** residente\
**Quiero** revisar y registrar un plan con sus importes y vencimientos\
**Para** organizar el pago de mi saldo en varias fechas

### Contexto

Se propone un plan para el residente autenticado de la unidad que adeuda una obligación con saldo positivo, suficiente para dividirse en dos importes de al menos un centavo, sin plan activo, intento de pago pendiente ni transferencia pendiente de resolución para esa obligación. El plan divide el saldo de esa obligación en dos cuotas sin recargos. El residente paga cada cuota con un método de HU-02, HU-03 o HU-04. Una cuota pendiente pasa a «Vencida» al día calendario siguiente de su vencimiento, en hora de Quito. El plan permanece activo, con el mismo calendario y sin recargos por mora. La primera cuota pendiente, vencida o vigente, conserva el orden de pago. El calendario se mantiene hasta completar ambas cuotas.

### Criterios de aceptación

- **Dado** que tengo una obligación que cumple los requisitos del plan, **cuando** previsualizo el calendario, **entonces** veo dos cuotas cuya suma es el saldo. La primera vence a los 10 días calendario del registro previsto y la segunda a los 40. Si sobra un centavo al dividir, se suma a la segunda.
- **Dado** que ya tengo un plan activo, un intento de pago pendiente o una transferencia pendiente de resolución para esa obligación, **cuando** intento registrar otro plan, **entonces** el sistema impide el registro e indica la condición que lo bloquea.
- **Dado** que confirmo el calendario de una obligación elegible, **cuando** el sistema registra el plan, **entonces** veo los dos importes, sus vencimientos calculados a partir de la fecha de registro y el próximo vencimiento. El saldo total sigue igual y no se genera un movimiento de pago.
- **Dado** que tengo dos cuotas pendientes, **cuando** inicio un pago del plan, **entonces** el sistema asocia la solicitud a la primera cuota pendiente por orden de vencimiento y solicita su importe íntegro.
- **Dado** que la primera cuota pendiente superó su fecha de vencimiento, **cuando** consulto el plan e inicio su pago, **entonces** la cuota aparece «Vencida» y todavía puedo pagar su importe original. El saldo total, el vencimiento de la segunda cuota y el orden de pago se conservan hasta que se aplique un pago.
- **Dado** que tengo un plan activo, **cuando** consulto las acciones disponibles en el plan, **entonces** puedo consultar el calendario original e iniciar el pago de la cuota pendiente. Las acciones disponibles para el plan activo son consultar y pagar.
- **Dado** que se aplica el pago íntegro de la primera cuota, **cuando** consulto el plan, **entonces** la primera figura pagada, el saldo total baja por el importe aplicado y la segunda queda como próxima cuota.
- **Dado** que se aplica el pago íntegro de la segunda cuota, **cuando** consulto el plan, **entonces** ambas figuran pagadas, el saldo de la obligación queda en cero y el plan figura completado.

### Prioridad

Media

### Estimación

5 puntos de historia.

### Dependencias

Saldo de la obligación, cálculo del calendario y aplicación de pagos de HU-02 a HU-04.

### Notas

CU-01 · Registrar Pago. El prototipo ilustra dos vencimientos. Los plazos de 10 y 40 días, la elegibilidad, el redondeo y el orden de asignación son propuestas del Grupo A.

La reprogramación y la cancelación de un plan activo quedan fuera del alcance inicial. La cancelación de una referencia de efectivo sigue disponible según HU-04 y permite cambiar de método para pagar la cuota.

---

## HU-06: Verificar pago

**Como** administrador\
**Quiero** revisar un pago registrado que esté pendiente de verificación y decidir si lo apruebo\
**Para** que el estado de cuenta refleje los pagos aprobados

### Contexto

El Administrador autenticado verifica transferencias acreditadas y cobros presenciales en efectivo dentro del condominio asignado. Consulta unidad, obligación o cuota del plan, método, referencia e importe esperado. Para una transferencia contrasta además el identificador, la fecha, la moneda, la referencia y el importe del abono acreditado. Para efectivo coteja la referencia presentada y cuenta el importe entregado. La bandeja de abonos sin conciliar muestra los datos bancarios, el motivo y la solicitud asociada cuando se conoce.

### Criterios de aceptación

- **Dado** que hay una transferencia acreditada pendiente de revisión o una referencia de efectivo presentada en administración, **cuando** abro el registro, **entonces** veo la unidad, la obligación o cuota, el importe esperado y la evidencia correspondiente al método para decidir si apruebo.
- **Dado** que el simulador confirma un abono con referencia ausente, desconocida o correspondiente a una solicitud cerrada, **cuando** el sistema recibe la acreditación, **entonces** registra el movimiento una sola vez en la bandeja de abonos sin conciliar, sin alterar saldo ni historial. Si carece de una solicitud vigente vinculada, el movimiento por sí solo no bloquea ninguna obligación.
- **Dado** que el residente autenticado o una persona sin permisos sobre el condominio intenta verificar, reasignar o tramitar una devolución, **cuando** el sistema evalúa sus permisos, **entonces** deniega la acción y conserva el pago, el saldo y el historial.
- **Dado** que hay una transferencia con referencia, moneda e importe coincidentes o un cobro presencial con referencia válida e importe exacto recibido, **cuando** apruebo el registro, **entonces** la aprobación y la actualización del estado de cuenta se completan juntas. El pago figura «Aplicado», el saldo baja una vez y el historial contiene un solo movimiento.
- **Dado** que el banco acreditó una transferencia y los datos del abono impiden asociarla con la obligación de la solicitud, **cuando** rechazo esa asociación e indico el motivo, **entonces** la solicitud queda «Pendiente de resolución», el residente puede consultar el motivo y el sistema bloquea otros intentos para la misma obligación hasta que el caso se resuelva. El saldo y el historial de pagos aplicados se conservan.
- **Dado** que recibí un comprobante de prueba cuyo identificador coincide con el abono sin conciliar o pendiente de resolución, cuya procedencia permite verificar que la solicitud de destino pertenece a la misma unidad y cuya moneda e importe coinciden con esa solicitud, **cuando** registro el motivo y apruebo la asociación a la obligación o primera cuota pendiente que admite ese abono, **entonces** el sistema aplica el movimiento una sola vez y el pago de destino queda «Aplicado». Si la solicitud de origen corresponde a otra obligación de la misma unidad, la cierra como «Reasignada», libera su bloqueo y solo actualiza el saldo y el historial de la obligación de destino.
- **Dado** que la evidencia no permite verificar la unidad, el abono no coincide con el importe o la moneda de la solicitud de destino, el movimiento ya fue usado o devuelto, o existe un intento incompatible en destino, **cuando** intento aprobar una asociación, **entonces** el sistema impide la aplicación, identifica la condición y conserva el saldo y el historial de ambas obligaciones cuando están identificadas.
- **Dado** que un abono acreditado sin aplicar queda sin conciliar o pendiente de resolución y decido tramitar su devolución, **cuando** registro el motivo y la solicitud de devolución al origen, **entonces** el abono queda reservado para esa devolución y conserva su estado de seguimiento hasta que el simulador confirme el resultado. La obligación original, si está identificada, mantiene su bloqueo.
- **Dado** que el simulador confirma la devolución íntegra por el identificador del movimiento, **cuando** el sistema procesa la confirmación, **entonces** la transferencia queda «Devuelta» en la bandeja y en el detalle de la solicitud vinculada, si existe. El saldo y el historial de pagos aplicados se conservan y se libera el bloqueo de la obligación original si estaba vinculada.
- **Dado** que el simulador rechaza una solicitud de devolución, **cuando** consulto el movimiento, **entonces** veo el motivo del fallo. El abono sigue pendiente, se conserva el bloqueo de la obligación original si estaba vinculada y puedo volver a tramitar la devolución o evaluar una asociación válida.
- **Dado** que al terminar la atención en caja queda un registro de efectivo vigente e identificable con un importe sin corregir, **cuando** lo rechazo e indico el motivo, **entonces** queda «Rechazado», el residente puede consultar el motivo y el saldo y el historial de pagos aplicados se conservan.
- **Dado** que un pago ya se aplicó, **cuando** se repite la confirmación bancaria, se reintenta la aprobación o se presenta otra vez la referencia de efectivo aplicada, **entonces** el sistema conserva un único movimiento en el historial y el saldo no vuelve a disminuir.
- **Dado** que dos solicitudes pretenden aplicar el mismo movimiento bancario acreditado, **cuando** el sistema intenta aprobar ambas, **entonces** como máximo una aplicación queda registrada para ese movimiento.
- **Dado** que una devolución está en trámite o ya fue confirmada, **cuando** se intenta aplicar o reasignar el mismo movimiento, **entonces** el sistema rechaza la acción. La aplicación o reasignación y la reserva para devolver compiten sobre el mismo movimiento, por lo que solo una puede registrarse.
- **Dado** que se aprueba, rechaza, reasigna o tramita la devolución de un pago, o que llega el resultado de una devolución, **cuando** el sistema registra el cambio, **entonces** queda una entrada de auditoría de solo lectura con fecha y hora, actor o simulador, identificador, estado anterior y nuevo, motivo cuando corresponda y obligación de origen y destino si están identificadas. El Administrador del condominio puede consultarla.

### Prioridad

Alta.

### Estimación

13 puntos de historia.

### Dependencias

Pago registrado o movimiento acreditado sin conciliar, permisos de Administrador del condominio, simulador bancario, datos del abono o recepción en efectivo y actualización del estado de cuenta.

### Notas

CU-03 · Verificar Pago. «Actualizar Estado de Cuenta» extiende «Verificar Pago» mediante «extend» bajo la condición [pago aprobado]. Para tarjeta, el mismo control de unicidad se aplica al procesar la confirmación definitiva de HU-02. La identidad del pago se controla mediante el identificador del proveedor con tarjeta, el identificador del abono en transferencia y la referencia única en efectivo. Stripe [5] documenta eventos duplicados como antecedente para este control.

La devolución se tramita por el importe íntegro y al origen del abono en el simulador. Una reasignación exige una solicitud de destino vigente sin otro intento incompatible y una obligación de la misma unidad verificada. Las devoluciones parciales y las reasignaciones entre unidades quedan fuera del alcance inicial. La estimación propuesta de 13 puntos cubre permisos, conciliación, resolución, auditoría y controles para evitar aplicaciones duplicadas.

## Referencias consultadas

1. [**ComunidadFeliz · Cómo visualizar el gasto común y consultar el historial de pagos**](https://ayuda.comunidadfeliz.com/como-se-visualiza-el-gasto-com%C3%BAn-cuando-eres-residente).
2. [**AppFolio · Portal del propietario y pagos en efectivo con ficha de pago**](https://www.appfolio.com/help/owner-portal).
3. [**Stripe · Ciclo de vida de los pagos electrónicos**](https://docs.stripe.com/payments/paymentintents/lifecycle).
4. [**Stripe · Transferencias bancarias, identificación y conciliación**](https://docs.stripe.com/payments/bank-transfers).
5. [**Stripe · Manejo de eventos duplicados**](https://docs.stripe.com/webhooks#handle-duplicate-events).