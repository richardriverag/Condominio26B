# Prompts de Wireframes Low-Fidelity — Módulo de Comunicación (GRF)

Este documento reúne los prompts estructurados para generar los wireframes de baja fidelidad del **Módulo GRF (Módulo de Comunicación)** en Figma o herramientas de generación de UI asistidas por IA.

---

## Prompt 1 — Flujo Completo e Integración Modular (Desktop App)

Ideal para generar una vista general de arquitectura de pantallas con etiquetas de flujo UML (`«include»`, `«extend»`), sincronización en tiempo real con Firebase y puntos de enlace ligeros hacia los módulos **GRB** (directorio de usuarios/roles), **GRC** (inmuebles/áreas comunes) y **GRE** (alertas de emergencia).

```text
Create a clean, structured, strictly low-fidelity grayscale wireframe for a Condominium Management Desktop Application (1280×800 frames on an 8px grid), focused on the GRF — Módulo de Comunicación module.

Visual Style & Layout Shell:

Strictly grayscale low-fidelity wireframe: Use only neutral grays (#F5F5F5 background, #FFFFFF cards, #E0E0E0 borders, #9E9E9E muted text/icons, #1F1F1F primary text/CTAs). No brand colors, gradients, shadows, or illustrations—use simple bounding boxes, placeholder text, and basic line icons.

Persistent Desktop Shell: Left sidebar (240px) + Top header bar (56px).

- Sidebar: GRF views (Tablero General, Mensajes Directos, Crear Reporte), Admin-only views (Enviar Comunicados, Gestionar Anuncios), and lightweight cross-links to GRB (Usuarios y Roles), GRC (Unidades y Áreas Comunes), and GRE (Alertas y Simulacros).

- - Top Bar: Module title, subtle refresh button ("Actualizar") with timestamp ("Última act.: 10:15"), notification bell badge, and current user role badge (Administrador, Residente, or Trabajador).

- Role Hierarchy Badges: Clearly distinguish exclusive Administrador actions from shared Usuario (Administrador, Residente, Trabajador) screens using solid vs. outlined grayscale pills.

	1.- Required Desktop Screens & Flows:

		- Administrador — Enviar Comunicados y Mensajes Masivos (GRF-CU01, CU02, CU03 → CU08):

		- 3-option audience selector: Residentes (CU01) with optional building/tower filter (GRC), Trabajadores (CU02) targeting guards/maintenance/staff (GRB), and Mensaje Global (CU03) for all active users.
		- Form fields: Title/Asunto, Message body, Priority selector (Informativo / Importante), and auto-checked checkbox "Notificar a los destinatarios (GRF-CU08)".

		- Primary button "Publicar y Notificar" + inline confirmation banner showing recipient count notified.

	2.- Administrador — Gestionar Anuncios Generales (GRF-CU06, CU07):

		- Management list with search bar and status filter.

		- Each announcement card shows title, date, target audience, status badge (Activo / Modificado), and admin-only buttons: "Modificar" (CU06) and "Eliminar" (CU07).

		- Include a Modal for Editing (title, content, audience) and a Confirmation Modal for Deleting ("¿Eliminar anuncio general? Esta acción lo quitará del tablero de todos los destinatarios.").

	3.- Usuario — Mensajes Directos (GRF-CU04 → CU08):

		- Two-column split view: Inbox on the left (search bar "Buscar usuario por nombre, rol o inmueble", "+ Nuevo mensaje directo" button, conversation list with role badges, snippet, unread dot) and Chat Thread on the right (incoming/outgoing bubbles, text input + Send button, and status tag "Notificación enviada — GRF-CU08 • Leída").

	4.- Usuario — Crear Reporte y Adjuntar Evidencia (GRF-CU05 ← CU09):

		- Form with Category dropdown (Mantenimiento, Seguridad, Convivencia, Inmueble/Área común), Subject/Título, Detailed description, and optional property/area selector (GRC).

		- Dashed optional dropzone labeled "Adjuntar evidencia — GRF-CU09 (opcional)" with "+ Adjuntar foto o archivo" and removable file preview chips.

		- Primary button "Crear Reporte" + confirmation banner with Ticket ID and status (Abierto / Enviado).

	5.- Tablero General y Centro de Notificaciones (GRF-CU08):

		- Unified notification and announcement feed for all roles with filter tabs: Todos, Globales, Anuncios, Directos, Reportes.

Wireframe Flow Arrows:
Add simple dashed flow arrows with labels connecting key actions:

	- Enviar comunicado → «include» Notificar a destinatarios (CU08)

	- Modificar / Eliminar → Actualiza tablero general

	- Crear reporte → «extend» Adjuntar evidencia (CU09)
```
