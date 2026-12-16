# Prompts de Wireframes Low-Fidelity — Módulo de Comunicación (GRF)

Este documento reúne los prompts estructurados para generar los wireframes de baja fidelidad del **Módulo GRF (Módulo de Comunicación)** en Figma o herramientas de generación de UI asistidas por IA.

---

## Prompt 1 — Flujo Completo e Integración Modular (Móvil / Tablet + Puntos de Entrada)

Ideal para generar una vista general de arquitectura de pantallas con etiquetas de flujo UML (`«include»`, `«extend»`), sincronización en tiempo real con Firebase y puntos de enlace ligeros hacia los módulos **GRB** (directorio de usuarios/roles), **GRC** (inmuebles/áreas comunes) y **GRE** (alertas de emergencia).

```text
Create a clean, structured low-fidelity wireframe in Figma for a condominium management mobile and tablet app (backed by Firebase), focusing specifically on the GRF (Módulo de Comunicación) module while keeping lightweight entry points to GRB (user/role directory for residents, workers, and admins), GRC (property/unit & common area reference for reports and segmented notices), and GRE (emergency/drill alert cross-link).

Design style constraints:
- Strictly low-fidelity grayscale wireframe: use neutral grays (#F5F5F5, #E0E0E0, #9E9E9E, #1F1F1F), simple bounding boxes, placeholder text, clear typography hierarchy, and basic icons—no final brand colors, gradients, shadows, or high-detail illustrations.
- Design for the role hierarchy defined in the use case model: clearly label role badges for "Administrador", "Residente", and "Trabajador", distinguishing exclusive Administrador actions from shared "Usuario" (Administrador, Residente, and Trabajador) flows.
- Include subtle real-time sync indicators (e.g., "Live sync") to reflect Firebase real-time updates for messages, announcements, and push/in-app notifications without cluttering the wireframe.

Required screens and flows:
1. Administrador — Enviar Comunicados y Mensajes Masivos (GRF-CU01, GRF-CU02, GRF-CU03 -> «include» GRF-CU08):
  - Audience/Channel selector with 3 distinct options:
    - "Enviar mensajes a residentes" (GRF-CU01) with optional building/tower filter (referencing GRC).
    - "Enviar comunicados a trabajadores" (GRF-CU02) targeting guards, maintenance, and staff (referencing GRB).
    - "Enviar mensajes globales" (GRF-CU03) targeting all residents and workers in the condominium.
  - Form fields: Title/Asunto, Message body, Priority tag ("Informativo" / "Importante"), and auto-checked notification indicator ("Notificar a los destinatarios — GRF-CU08").
  - Primary CTA button: "Publicar y Notificar" with confirmation banner showing recipient count notified.

2. Administrador — Gestionar Anuncios Generales: Modificar y Eliminar (GRF-CU06, GRF-CU07):
  - Admin management view of published general announcements.
  - Each announcement card includes role-restricted action buttons: "Modificar" (GRF-CU06) and "Eliminar" (GRF-CU07).
  - Include an inline/modal edit state for modifying title, content, and target audience, plus a wireframe confirmation modal for deleting ("¿Eliminar anuncio general? Esta acción lo quitará del tablero de todos los destinatarios").

3. Usuario (Administrador, Residente y Trabajador) — Mensajes Directos (GRF-CU04 -> «include» GRF-CU08):
  - Two-step flow: Direct Messages Inbox + Conversation Thread.
  - Inbox: Search bar ("Buscar usuario por nombre, rol o inmueble"), "Nuevo mensaje directo" button, and conversation list displaying user name, role badge ("Residente" / "Trabajador" / "Administrador" via GRB), last message snippet, and unread indicator.
  - Thread view: Chat bubbles, text input with send button, and automatic delivery/notification status tag ("Notificación enviada al destinatario — GRF-CU08").

4. Usuario (Administrador, Residente y Trabajador) — Crear Reporte y Adjuntar Evidencia (GRF-CU05 <- «extend» GRF-CU09):
  - Form screen accessible to any "Usuario" (Residente, Trabajador, Administrador).
  - Form fields: Category selector (e.g., Mantenimiento, Seguridad, Convivencia, Inmueble/Área común), Subject/Título, Detailed description, and optional property/area selector (GRC).
  - Optional extension block ("Adjuntar evidencia — GRF-CU09"): expandable section or dashed upload dropzone ("+ Adjuntar foto o archivo de evidencia") with removable file preview chips.
  - Primary CTA button: "Crear Reporte" + confirmation state showing ticket ID and status ("Enviado").

5. Tablero General y Centro de Notificaciones (GRF-CU08):
  - Unified feed where Residentes, Trabajadores, and Administradores view incoming broadcasts, general announcements, direct message alerts, and report updates, filterable by type ("Todos", "Globales", "Anuncios", "Directos", "Reportes").

Include simple wireframe navigation arrows or flow labels connecting key actions (e.g., "Enviar mensaje/comunicado -> «include» Notificar a destinatarios (CU08)", "Crear reporte -> «extend» Adjuntar evidencia (CU09)", "Modificar/Eliminar -> Actualiza tablero general") and keep spacing consistent on an 8px grid with responsive mobile frames (390x844) and an optional desktop/tablet view for the Administrador console.
```

---

## Prompt 2 — Alcance Estricto de 6 Pantallas Móviles (`390x844px`)

Ideal para generar exactamente las 6 pantallas principales lado a lado sin barras de navegación inferiores ni pantallas de otros módulos fuera del alcance de **GRF**.

```text
Create ONLY 6 low-fidelity grayscale wireframe screens (390x844px) for the "Módulo de Comunicación (GRF)" feature of a condominium mobile app.

STRICT SCOPE RULE:
- Generate ONLY the 6 screens listed below.
- DO NOT create a bottom navigation bar with other app modules.
- DO NOT generate screens for payments, finances, amenity reservations, user registration, property management, or visitor check-in.
- Use strictly low-fidelity grayscale styling (#FFFFFF background, #F2F2F2 cards, #CCCCCC borders, #333333 text, basic wireframe boxes and placeholder icons). No colors, no photos, no gradients.

Generate these exact 6 screens side by side:

1. Screen 1: [Administrador] Enviar Comunicado o Mensaje Masivo (GRF-CU01, CU02, CU03 + CU08)
  - Header: "Nuevo Comunicado" + Role badge "Administrador".
  - Segmented selector for target audience (3 options): "Residentes" | "Trabajadores" | "Global (Todos)".
  - Form inputs: "Asunto / Título", "Mensaje" (multiline text area), and a locked/checked toggle "Notificar automáticamente a los destinatarios".
  - Primary button: "Enviar y Notificar".
  - Below the button: wireframe status banner "Estado: Notificación enviada a destinatarios".

2. Screen 2: [Administrador] Gestionar Anuncios Generales (GRF-CU06, CU07)
  - Header: "Anuncios Generales" + Role badge "Administrador".
  - Vertical list of 3 published announcement cards. Each card shows: Title, Audience tag ("Global" / "Residentes" / "Trabajadores"), Date, and two action buttons: "Modificar" and "Eliminar".
  - Overlay/bottom wireframe confirmation box illustrating deletion/edition: "¿Confirmar acción sobre anuncio general?" with buttons "Cancelar" and "Confirmar".

3. Screen 3: [Usuario] Bandeja de Mensajes Directos (GRF-CU04)
  - Header: "Mensajes Directos" + Role badge "Usuario (Residente / Trabajador / Admin)".
  - Search input ("Buscar residente, trabajador o admin...") and compact button "+ Nuevo Mensaje".
  - Vertical list of 4 wireframe conversation rows. Each row shows: Avatar placeholder, User Name, Role tag ("Residente - T1 302" / "Trabajador" / "Admin"), Message preview, Timestamp, and Unread badge.

4. Screen 4: [Usuario] Conversación Directa (GRF-CU04 + CU08)
  - Header: Back arrow + Recipient Name ("Carlos Méndez") + Role badge ("Trabajador").
  - Wireframe chat area with 3 message bubbles (incoming and outgoing).
  - Small system indicator below the last sent bubble: "✓ Destinatario notificado".
  - Bottom input bar: text field "Escribir mensaje directo..." + "Enviar" icon button.

5. Screen 5: [Usuario] Crear Reporte con Evidencia Opcional (GRF-CU05 + CU09)
  - Header: "Crear Reporte" + Role badge "Usuario (Residente / Trabajador / Admin)".
  - Form inputs: Dropdown "Tipo de reporte", text input "Título del reporte", multiline text area "Descripción del incidente o novedad".
  - Optional extension box labeled "Adjuntar Evidencia (Opcional)": dashed wireframe upload area "+ Subir foto o documento" and 1 attached placeholder chip ("foto_evidencia.jpg [x]").
  - Primary button: "Enviar Reporte".

6. Screen 6: [Compartido] Tablero de Anuncios y Notificaciones (GRF-CU08)
  - Header: "Comunicados y Avisos" + Role filter tabs ("Todos | Residentes | Trabajadores | Global").
  - Vertical list of 4 wireframe notification/announcement cards showing: Category badge ("Global" / "Trabajadores" / "Residentes"), Title, Short excerpt, Timestamp, and Status tag ("Nuevo" / "Leído").
```