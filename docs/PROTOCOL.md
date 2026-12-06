# Integración del motor AETHERIUM PACK

Implementa componentes visuales y adaptadores de pantallas. No es autoridad de datos ni permisos.

Componentes base: contenedor y layout adaptable, panel, botón, pestaña, lista, ficha, tooltip, modal, slots y estados normal/hover/seleccionado/deshabilitado/cargando.

Cada adaptador declara pantalla objetivo, áreas controladas e interacciones preservadas. Si no puede garantizar slots, clics, recetas, tooltips o modelo del jugador, debe desactivarse y permitir fallback vanilla.

AETHERIUM-IMAGENES consume esta API. CONTROLGUI-GENERAL entrega datos y valida acciones. Mantener dependencias mínimas y versionadas.