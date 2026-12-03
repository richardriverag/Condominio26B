-----Prompt1
Create a clean, structured low-fidelity wireframe in Figma for a condominium management mobile and tablet app (backed by Firebase), focusing specifically on the GRE (Check-in) module while keeping lightweight entry points to GRC (property/unit lookup), GRB (user/role/emergency contact lookup), and GRF (broadcast alerts/announcements).

Design style constraints:
- Strictly low-fidelity grayscale wireframe: use neutral grays (#F5F5F5, #E0E0E0, #9E9E9E, #1F1F1F), simple bounding boxes, placeholder text, clear typography hierarchy, and basic icons—no final brand colors, gradients, shadows, or high-detail illustrations.
- Design for three role-based views/flows clearly labeled with role badges: Guardia (Guard), Residente (Resident), and Administrador (Administrator).
- Include subtle real-time sync indicators (e.g., "Live sync") to reflect Firebase real-time updates without cluttering the wireframe.

Required screens and flows:
1. Guardia — Registrar Entrada de Visitante (GRE):
   - Form fields: Visitor name, ID/document (optional), date & time (auto-filled, editable), visit reason/motivo, and resident/unit selector (referencing GRC property & GRB user/role).
   - "Coordinar y asignar parqueadero de visita" section: toggle/selector for visitor parking availability, suggested/available spot badge, and assign action.
   - Primary CTA button: "Registrar entrada" + quick shortcut to "Enviar alerta rápida de emergencia o simulacro".
2. Residente — Programar Llegada de Visitante (GRE):
   - Form/flow to schedule an upcoming visitor (visitor name, expected date/time window, reason, optional parking request).
   - Clear feedback/confirmation state showing "Notificar llegadas programadas" (alerting guard/system) and status badge (Scheduled / Arrived / Expired).
3. Historial de Llegadas (Guardia, Residente y Administrador — GRE):
   - Filterable log/list of visitor arrivals by date, status (active inside, scheduled, completed), unit/inmueble (GRC), or visitor name.
   - Row items showing visitor name, assigned parking spot (if any), resident/unit, timestamp, and status. (Role permissions adapted: Resident sees their own unit's arrivals; Guard and Admin have broader operational/audit filtering).
4. Administrador — Configurar Límite de Parqueaderos de Visita (GRE):
   - Dedicated configuration screen/panel with numeric stepper or input for maximum visitor parking slots, current occupancy counter, and save/reset controls.
5. Alerta Rápida de Emergencia o Simulacro (Guardia y Administrador — GRE -> GRB & GRF):
   - Prominent, distinct emergency/drill trigger screen or modal with type selector ("Emergencia" vs. "Simulacro"), severity/message note, two-step confirmation ("Mantener o confirmar envío") to prevent accidental taps, and confirmation view showing integration hooks to consult emergency contacts/roles (GRB) and broadcast alerts/notices (GRF).

Include simple wireframe navigation arrows or flow labels connecting key actions (e.g., "Registrar entrada -> Asigna parqueadero + Vincula inmueble/residente", "Programar llegada -> Notifica llegada", "Alerta rápida -> Difunde aviso/alerta") and keep spacing consistent on an 8px grid with responsive mobile frames (390x844) and an optional tablet/desktop kiosk view for the guard desk.
# Wireframe Prompt 2 — Visitor Check-in (6 Screens)
-------Prompt2
Create ONLY 6 low-fidelity grayscale wireframe screens (390x844px) for the "Visitor Check-in" feature of a condominium mobile app.

STRICT SCOPE RULE:
- Generate ONLY the 6 screens listed below.
- DO NOT create a bottom navigation bar with other app modules.
- DO NOT generate screens for payments, finances, amenity reservations, user registration, property management, or general announcements.
- Use strictly low-fidelity grayscale styling (#FFFFFF background, #F2F2F2 cards, #CCCCCC borders, #333333 text, basic wireframe boxes and placeholder icons). No colors, no photos, no gradients.

Generate these exact 6 screens side by side:
1. Screen 1: [Guardia] Registrar Entrada de Visitante
   - Header: "Registrar Entrada" + Role badge "Guardia".
   - Form inputs: "Nombre del visitante", "Motivo de visita", "Fecha y hora" (auto-filled field), and a dropdown selector "Residente e Inmueble destino".
   - Sub-section inside the form: "Asignar Parqueadero de Visita" with a toggle switch ("Requiere parqueadero") and a simple grid/selector showing available spots (e.g., V-01, V-02, V-03).
   - Primary button: "Confirmar Ingreso".
2. Screen 2: [Residente] Programar Llegada de Visitante
   - Header: "Programar Visita" + Role badge "Residente".
   - Form inputs: "Nombre del visitante", "Fecha esperada", "Hora estimada", "Motivo", and a checkbox "Solicitar parqueadero de visita".
   - Primary button: "Programar y Notificar a Garita".
   - Below the button: a small wireframe banner showing "Estado: Notificación enviada a garita".
3. Screen 3: [Compartido] Registro Histórico de Llegadas
   - Header: "Historial de Llegadas" + Role filter tabs ("Guardia | Residente | Admin").
   - Search input ("Buscar por visitante o inmueble") and Date filter dropdown.
   - Vertical list of 4 wireframe cards. Each card shows: Visitor Name, Destination Unit (e.g., "Torre A - 302"), Date & Time, Parking badge (e.g., "Parqueadero V-02" or "Sin vehículo"), and Status tag ("En sitio" / "Programado" / "Finalizado").
4. Screen 4: [Guardia / Admin] Alerta Rápida de Emergencia o Simulacro
   - Header: "Alerta Rápida" + Role badge "Guardia / Admin".
   - Two large selectable option cards: "Emergencia Real" and "Simulacro".
   - Optional text area: "Nota breve de ubicación o incidente".
   - Warning box indicating: "Se notificará inmediatamente a residentes y contactos de emergencia".
   - Large high-contrast wireframe button: "ENVIAR ALERTA AHORA".
5. Screen 5: [Guardia / Admin] Confirmación de Alerta Enviada
   - Header: "Estado de Alerta".
   - Wireframe status box: "Alerta difundida correctamente".
   - Summary list showing: Tipo de alerta, Hora de envío, and a quick-access list of "Contactos de Emergencia Activos" (3 placeholder rows with phone icons).
   - Secondary button: "Volver al Check-in".
6. Screen 6: [Administrador] Configurar Límite de Parqueaderos
   - Header: "Configuración de Parqueaderos" + Role badge "Administrador".
   - Metric summary box: "Ocupación actual: 8 / 15 espacios".
   - Numeric stepper control ("-") [ 15 ] ("+") labeled "Límite máximo de parqueaderos de visita".
   - Primary button: "Guardar Configuración".
