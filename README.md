# AETHERIUM-PACK

**Este repositorio NO es un resource pack de texturas de Minecraft.**

Es un mod cliente Fabric 26.4.1 / Java 25 que funciona como motor gráfico compartido para las interfaces AETHERIUM:
- Paneles personalizados con opacidad mínima del 95%.
- Botones con estados normal, hover, seleccionado y deshabilitado.
- Etiquetas centradas cuando caben, con margen seguro para textos largos.
- Primitivas reutilizables para IMAGENES; GUI-MOD coordina la navegación y usa IMAGENES como pantalla cuando está instalado.
- Fallback independiente cuando PACK no está instalado: IMAGENES conserva sus propios paneles y botones.

No contiene menús completos ni autoridad de servidor. Las acciones y permisos pertenecen a CONTROLGUI y a los módulos de juego.

## Diferencia con un resource pack
Un resource pack independiente para nuevos bloques, minerales, maderas, modelos y sonidos será otro proyecto. No debe mezclarse con este motor de interfaz.

## Compatibilidad
- Minecraft 26.4.1
- Fabric Loader 0.16.10+
- Java 25
- Fabric API 0.119.2+26.4.1

Versión actual: `0.1.3`.

IMAGENES integra el renderizador mediante un adaptador opcional. GUI-MOD coordina las pantallas y no requiere que PACK esté instalado para abrir sus rutas.
