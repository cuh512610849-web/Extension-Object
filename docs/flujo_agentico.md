# Flujo agéntico asistido

## Objetivo

Analizar el Boss Rush existente, integrar el patrón estructural Extension Object de forma
modular y jugable, conservar las mecánicas previas y entregar documentación SVG en español.
El repositorio final debe llamarse `Extension Object`.

## Entradas

- Workspace Java con Boss Rush, patrón Flyweight y patrón Bridge.
- JDK 17, Apache Maven y Git.
- Requisitos funcionales para registros, extensiones opcionales, salida explícita de
  extensiones ausentes y recorrido completo de combate.
- Entregables: README, este documento y dos diagramas SVG.

## Pasos seguidos

1. Se revisaron Maven, código fuente, pruebas, documentación y estado Git existentes.
2. Se verificó que el Boss Rush tenía tres jefes y que Flyweight y Bridge debían conservarse.
3. Se creó `ObjetoBaseExtensible` con registro por `Class<T>` y consulta `Optional<T>`.
4. Se creó `DocumentoRegistro` como contrato principal y dos objetos concretos:
   `ExpedienteJefe` y `RegistroCombate`.
5. Se separaron `Exportable` e `Imprimible` como capacidades independientes.
6. Se crearon `DocumentoSistema` e `InformeRecompensa` como implementaciones concretas.
7. Se añadió `DemostracionExtensionObject` para mostrar una extensión disponible y una ausente.
8. Se incorporó un `RegistroCombate` a cada pelea y una acción del menú de combate.
9. Se agregó al menú principal una opción directa de Extension Object.
10. Se actualizaron Maven y pruebas JUnit.
11. Se reemplazaron los SVG anteriores por los dos SVG obligatorios de Extension Object.
12. Se actualizaron README y documentación con los resultados de compilación y ejecución.

## Agentes o herramientas utilizadas

- GitHub Copilot en VS Code: análisis del repositorio, diseño, edición y documentación.
- PowerShell y Git: inspección del estado, compilación y publicación.
- Apache Maven 3 y JUnit 5: compilación, pruebas y empaquetado.
- Java JDK 17: ejecución del programa.
- XML/SVG: construcción manual de los diagramas UML.

GitHub Copilot actuó como asistente de programación. Las decisiones de integración, el diseño
de paquetes y la validación final permanecen sujetas a revisión humana.

## Archivos creados o modificados

- `pom.xml`: nombre y artefacto del proyecto.
- `src/main/java/base/`: objeto extensible, contrato principal y documentos concretos.
- `src/main/java/extensiones/`: tipos e implementaciones opcionales.
- `src/main/java/cliente/DemostracionExtensionObject.java`: demostración independiente.
- `src/main/java/juego/BossRush.java`: consulta de extensiones dentro del combate.
- `src/main/java/ui/Principal.java`: opción de demostración directa.
- `src/test/java/extensiones/ObjetoBaseExtensibleTest.java`: registro, ausencia y contratos.
- `README.md`: caso de uso, patrón, estructura, requisitos y ejecución.
- `docs/flujo_agentico.md`: registro de trabajo asistido.
- `docs/uml/diagrama_clases_extension_object.svg`: diagrama de roles.
- `docs/uml/diagrama_secuencia_extension_object.svg`: registro, consulta y ausencia.

## Validación humana realizada

La validación realizada fue:

- `mvn clean test` terminó con 5 pruebas aprobadas y 0 errores.
- `mvn clean package` generó `target/extension-object-boss-rush-1.0.0.jar`.
- La ejecución del JAR mostró el menú y completó la demostración directa de
  `Exportable` e `Imprimible`, incluyendo el caso donde `Imprimible` está ausente.
- Una simulación completa llegó a la victoria sobre los tres jefes.
- Los archivos SVG contienen exactamente los dos nombres exigidos y están dentro de
  `docs/uml/`.
- La persona responsable debe confirmar el remoto público y la URL del repositorio final
  llamado `Extension Object`.
