# Flujo agéntico asistido

## Objetivo

Reemplazar el proyecto previo basado en Proxy por un sistema Java completamente jugable
basado en el patrón estructural Bridge. Integrar el patrón en un Boss Rush temático,
demostrar las cuatro combinaciones solicitadas, documentar el diseño y publicar el
resultado en un repositorio completamente nuevo denominado `GoF-Bridge`.

## Entradas

- Workspace existente con código Java, Maven y un proyecto previo de Proxy.
- Requisitos funcionales del patrón Bridge con dos abstracciones refinadas y dos canales.
- Necesidad de preservar una mecánica completa de juego en lugar de una demostración aislada.
- Entregables obligatorios: README, flujo agéntico y dos diagramas SVG.

## Pasos seguidos

1. Se inspeccionaron Maven, Git, código fuente, pruebas y documentación existentes.
2. Se confirmó que no existía una implementación previa de Boss Rush reutilizable.
3. Se eliminó el código de Proxy y se retiraron sus artefactos UML antiguos.
4. Se creó la jerarquía `Notificacion` y sus variantes básica y urgente.
5. Se creó el implementador `CanalNotificacion` y los canales consola/correo.
6. Se diseñó el modelo jugable con cazador, jefes, fases, ataque especial y pociones.
7. Se integró el Bridge en combate, victoria, derrota, fase crítica y récord.
8. Se añadió un menú con demostración directa de las cuatro combinaciones.
9. Se añadieron pruebas JUnit de las variantes, canales y cambio dinámico.
10. Se actualizaron POM, README y documentación.
11. Se generaron los dos diagramas UML exclusivos en SVG.
12. Se ejecutaron limpieza, compilación, pruebas y una ejecución automatizada del menú.

## Agentes o herramientas utilizadas

- GitHub Copilot en VS Code: análisis, implementación, documentación y revisión.
- PowerShell: inspección de Git y ejecución de Maven.
- Apache Maven 3 y JUnit 5: compilación y pruebas.
- Java JDK 17: ejecución del JAR.
- SVG escrito como texto XML: documentación visual de clases y secuencia.

GitHub Copilot fue utilizado como asistente de programación. Las decisiones de arquitectura,
las prioridades del juego y las validaciones finales fueron revisadas por la persona
responsable del proyecto.

## Archivos creados o modificados

- `pom.xml`: artefacto y clase principal Bridge.
- `src/main/java/notificaciones/abstraccion/`: base y abstracciones refinadas.
- `src/main/java/notificaciones/implementacion/`: interfaz del canal.
- `src/main/java/notificaciones/canales/`: implementadores consola y correo.
- `src/main/java/juego/`: cazador, jefe y flujo Boss Rush.
- `src/main/java/ui/Principal.java`: menú principal y demostración directa.
- `src/test/java/notificaciones/NotificacionBridgeTest.java`: pruebas enfocadas al patrón.
- `README.md`: explicación completa, estructura y ejecución.
- `docs/flujo_agentico.md`: este registro.
- `docs/uml/diagrama_clases_bridge.svg`: jerarquías y composición.
- `docs/uml/diagrama_secuencia_bridge.svg`: secuencia entre cliente, abstracciones y canales.

## Validación humana realizada

La persona responsable debe comprobar y registrar:

- Maven compila sin fuentes obsoletas de Proxy.
- Las pruebas JUnit pasan.
- El JAR inicia y muestra el menú sin errores.
- La opción de las cuatro combinaciones muestra los cuatro resultados independientes.
- El Boss Rush permite jugar los tres jefes hasta victoria o derrota.
- Las alertas críticas aparecen en fase crítica y ataque definitivo.
- Los diagramas SVG son legibles y contienen ambos roles de jerarquía.
- El remoto GitHub apunta únicamente al repositorio nuevo `GoF-Bridge`.
