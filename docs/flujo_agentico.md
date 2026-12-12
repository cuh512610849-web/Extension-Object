# Flujo agéntico asistido

## Objetivo

Integrar el patrón estructural Flyweight en el Boss Rush existente, conservar la mecánica
jugable y entregar README, pruebas, código, documentación y UML según los criterios
solicitados. Al finalizar se debe publicar el código en un repositorio completamente nuevo
llamado `GoF-Flyweight`.

## Entradas

- Workspace existente con código Java, Maven y mecánica previa de Boss Rush.
- Requisitos: caché interna, cuatro tipos compartidos como máximo, estado extrínseco,
  demostración directa y integración visible en combate.
- Entregables obligatorios: README, flujo agéntico y dos diagramas UML SVG.

## Pasos seguidos

1. Se inspeccionaron Maven, Git, código fuente, pruebas y documentación existentes.
2. Se confirmó que el Boss Rush ya contenía tres jefes, cazador, fases y resultado final.
3. Se diseñó `ElementoArena` como interfaz y `TipoElementoArena` como tipo inmutable.
4. Se creó `FabricaElementosArena` con caché `Map<String, ElementoArena>`.
5. Se creó `InstanciaElemento` para guardar coordenadas `x`, `y` y estado activo.
6. Se añadió `DemostracionFlyweight` con 24 ubicaciones y 4 tipos únicos.
7. Se integró el escenario de 24 elementos al iniciar cada jefe y entrar en fase crítica.
8. Se convirtió el menú principal para ofrecer Boss Rush y demostración directa.
9. Se reemplazaron las pruebas previas por pruebas JUnit de reutilización e identidad.
10. Se actualizaron POM, README y documentación.
11. Se retiraron los SVG antiguos de Bridge y se generaron los dos SVG de Flyweight.
12. Se ejecutarán limpieza, compilación, pruebas y ejecución automatizada.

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

- `pom.xml`: artefacto y clase principal Flyweight.
- `src/main/java/flyweight/`: interfaz y tipo concreto compartido.
- `src/main/java/fabrica/`: caché y contador de instancias únicas.
- `src/main/java/contexto/`: estado extrínseco y demostración directa.
- `src/main/java/juego/`: cazador, jefe y flujo Boss Rush.
- `src/main/java/ui/Principal.java`: menú principal y demostraciones.
- `src/test/java/flyweight/FabricaElementosArenaTest.java`: reutilización e identidad.
- `README.md`: explicación completa, estructura y ejecución.
- `docs/flujo_agentico.md`: este registro.
- `docs/uml/diagrama_clases_flyweight.svg`: roles y estado intrínseco/extrínseco.
- `docs/uml/diagrama_secuencia_flyweight.svg`: caché y delegación por ubicación.

## Validación humana realizada

Antes de dar por terminado el trabajo, la persona responsable debe comprobar:

- Maven compila sin errores y todas las pruebas JUnit pasan.
- El JAR inicia y muestra el menú sin errores.
- La opción directa renderiza 24 ubicaciones reutilizando cuatro tipos.
- Los valores `identityHashCode` confirman referencias compartidas.
- El Boss Rush permite completar los tres combates hasta victoria o derrota.
- Los diagramas SVG son legibles, no tienen texto superpuesto y están en `docs/uml`.
- El remoto GitHub apunta únicamente al repositorio nuevo `GoF-Flyweight`.
