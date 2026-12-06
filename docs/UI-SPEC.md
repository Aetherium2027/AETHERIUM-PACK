# AETHERIUM UI Engine — especificación

## Pantallas
- `player/home`: Razas, Clases, Habilidades, Rangos, Divinidades, Inventario, Misiones, Facciones y Mundo.
- `architect/home`: Mundos, Entidades, NPC, Divinidades, Razas y Clases, Reinos, Economía, Misiones, Eventos y Sistema.
- Fichas individuales: retrato/modelo estilo Minecraft, descripción, lore, atributos, requisitos, habilidades/evoluciones y acción contextual.

## Interacción
Cada icono abre su submenú; cada entrada abre su ficha. Breadcrumb, volver y cerrar siempre disponibles. A+E abre el menú de jugador y debe poder reasignarse. `/aetherium` y `/arquitecto` son comandos de servidor; el panel Arquitecto exige autorización server-side.

## Arte
PNG transparente + JSON + animaciones. Estados normal, hover, seleccionado, bloqueado y desactivado. El motor compartido representa los botones deshabilitados sin interacción y mantiene paneles con opacidad mínima del 95%. Las etiquetas se centran si caben; las largas conservan margen lateral seguro. Emblemas originales AETHERIUM; no se usan ítems vanilla como logotipos.

## Diseño
Pantalla fullscreen adaptable, sin pausar el mundo cuando corresponda, escalado por resolución y compatibilidad con HUD externo.
